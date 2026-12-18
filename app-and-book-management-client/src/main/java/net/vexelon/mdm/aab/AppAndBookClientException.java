package net.vexelon.mdm.aab;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import net.vexelon.mdm.aab.model.ErrorResponse;
import net.vexelon.mdm.shared.http.HttpClientWrapperException;
import net.vexelon.mdm.shared.util.JsonUtil;

/**
 * Thrown when the App and Book Management client fails to process its input or an API response.
 */
public class AppAndBookClientException extends RuntimeException {

	private final int    errorNumber;
	private final String errorMessage;
	private final int    statusCode;

	public AppAndBookClientException(String message, Throwable cause) {
		super(message, cause);
		this.errorNumber = 0;
		this.errorMessage = "";
		this.statusCode = 0;
	}

	public AppAndBookClientException(@Nonnull HttpClientWrapperException exception) {
		this(exception, parseErrorResponse(exception.getStatusLine()));
	}

	private AppAndBookClientException(HttpClientWrapperException exception, ParsedError parsed) {
		super(parsed.error() == null ?
				exception.getMessage() :
				"%s (%d) %s".formatted(exception.getMessage(), parsed.error().errorNumber(),
						parsed.error().errorMessage()), exception);
		this.statusCode = exception.getStatusCode();
		this.errorNumber = parsed.error() == null ? 0 : parsed.error().errorNumber();
		this.errorMessage = parsed.error() == null ? exception.getStatusLine() : parsed.error().errorMessage();
		if (parsed.failure() != null) {
			addSuppressed(parsed.failure());
		}
	}

	private record ParsedError(@Nullable ErrorResponse error, @Nullable JsonProcessingException failure) {}

	private static ParsedError parseErrorResponse(String body) {
		if (!body.contains("\"errorNumber\"")) {
			return new ParsedError(null, null);
		}
		try {
			return new ParsedError(JsonUtil.createObjectMapper().readValue(body, ErrorResponse.class), null);
		} catch (JsonProcessingException e) {
			return new ParsedError(null, e);
		}
	}

	/**
	 * @return the Apple error number, e.g. {@code 9601}, or {@code 0} if the response carried no error payload
	 */
	public int getErrorNumber() {
		return errorNumber;
	}

	@Nonnull
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * @return the HTTP status code of the failed response, or {@code 0} if there was none
	 */
	public int getStatusCode() {
		return statusCode;
	}
}
