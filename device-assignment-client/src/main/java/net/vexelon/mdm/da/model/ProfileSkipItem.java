package net.vexelon.mdm.da.model;

import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.annotation.Nonnull;

import java.util.Arrays;
import java.util.Optional;

/**
 * The list of skip keys for setup panes.
 *
 * @see <a href="https://developer.apple.com/documentation/devicemanagement/skipkeys">devicemanagement/skipkeys</a>
 */
public enum ProfileSkipItem {
	/**
	 * Skips the Accessibility pane.
	 * <p>
	 * Availability: macOS 11+
	 */
	ACCESSIBILITY("Accessibility", OsType.MACOS),

	/**
	 * Skips Apple Account setup.
	 * <p>
	 * Availability: iOS 7+, tvOS 10.2+, macOS 10.9+, visionOS 26+
	 */
	APPLE_ID("AppleID", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the App Analytics pane.
	 * <p>
	 * Availability: iOS 7+, tvOS 10.2+, macOS 10.9+, visionOS 26+
	 */
	DIAGNOSTICS("Diagnostics", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Hides and disables the passcode pane.
	 * <p>
	 * Availability: iOS 7+, macOS 10.9+, visionOS 26+
	 */
	PASSCODE("Passcode", OsType.IOS, OsType.MACOS, OsType.VISIONOS),

	/**
	 * Disables restoring from backup.
	 * <p>
	 * Availability: iOS 7+ and macOS 10.9+
	 */
	RESTORE("Restore", OsType.IOS, OsType.MACOS),

	/**
	 * Skips Terms and Conditions.
	 * <p>
	 * Availability: iOS 7+, tvOS 10.2+, macOS 10.9+, visionOS 26+
	 */
	TOS("TOS", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips biometric setup.
	 * <p>
	 * Availability: iOS 8.1+, macOS 10.12.4+, visionOS 26+
	 */
	BIOMETRIC("Biometric", OsType.IOS, OsType.MACOS, OsType.VISIONOS),

	/**
	 * Skips Apple Pay setup.
	 * <p>
	 * Availability: iOS 8.1+ and macOS 10.12.4+, visionOS 26+
	 */
	PAYMENT("Payment", OsType.IOS, OsType.MACOS, OsType.VISIONOS),

	/**
	 * Skips zoom setup.
	 * <p>
	 * Availability: iOS 8.3+ (removed in iOS 17), visionOS 26+
	 */
	@Deprecated(since = "iOS 17", forRemoval = true) ZOOM("Zoom", true, OsType.IOS, OsType.VISIONOS),

	/**
	 * If the Restore pane is not skipped, removes the Move from Android option in the Restore pane.
	 * <p>
	 * Availability: iOS 9+
	 */
	ANDROID("Android", OsType.IOS),

	/**
	 * Skips the iMessage pane.
	 * <p>
	 * Availability: iOS 10+
	 */
	MESSAGING_ACTIVATION_USING_PHONE_NUMBER("MessagingActivationUsingPhoneNumber", OsType.IOS),

	/**
	 * Skips the Keyboard pane. This pane isn't always skippable because it appears before the device retrieves the
	 * Cloud Configuration from the server.
	 * <p>
	 * Availability: iOS 13+, macOS 15+
	 */
	KEYBOARD("Keyboard", OsType.IOS, OsType.MACOS),

	/**
	 * Skips the screen for watch migration.
	 * <p>
	 * Availability: iOS 11+
	 */
	WATCH_MIGRATION("WatchMigration", OsType.IOS),

	/**
	 * Skips the privacy pane.
	 * <p>
	 * Availability: iOS 11.3+, tvOS 11.3+, macOS 10.13.4+, visionOS 26+
	 */
	PRIVACY("Privacy", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the iMessage and FaceTime screen.
	 * <p>
	 * Availability: iOS 12+
	 */
	IMESSAGE_AND_FACETIME("iMessageAndFaceTime", OsType.IOS),

	/**
	 * Skips the Screen Time pane.
	 * <p>
	 * Availability: iOS 12+, macOS 10.15+, visionOS 26+
	 */
	SCREEN_TIME("ScreenTime", OsType.IOS, OsType.MACOS, OsType.VISIONOS),

	/**
	 * Skips the add cellular plan pane.
	 * <p>
	 * Availability: iOS 12+
	 */
	SIM_SETUP("SIMSetup", OsType.IOS),

	/**
	 * Disables Location services.
	 * <p>
	 * Availability: iOS 7+, macOS 10.11+, tvOS 10.2+, visionOS 26+
	 */
	LOCATION("Location", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the mandatory software update screen.
	 * <p>
	 * Availability: iOS 12+, macOS 15.4+, tvOS 27.3+, visionOS 26+
	 */
	SOFTWARE_UPDATE("SoftwareUpdate", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the Choose Your Look screen.
	 * <p>
	 * Availability: iOS 13+ and macOS 10.14+
	 */
	APPEARANCE("Appearance", OsType.IOS, OsType.MACOS),

	/**
	 * Skips Device to Device Migration pane.
	 * <p>
	 * Availability: iOS 12.4+
	 */
	DEVICE_TO_DEVICE_MIGRATION("DeviceToDeviceMigration", OsType.IOS),

	/**
	 * Skips the Dictation pane. This pane isn’t always skippable because it appears before the device retrieves the
	 * Cloud Configuration from the server.
	 * <p>
	 * Availability: iOS 13+
	 */
	SPOKEN_LANGUAGE("SpokenLanguage", OsType.IOS),

	/**
	 * Skips the Get Started pane.
	 * <p>
	 * Availability: iOS 13+, macOS 15+, tvOS 27.3+, visionOS 26+
	 */
	WELCOME("Welcome", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the Restore Completed pane.
	 * <p>
	 * Availability: iOS 14+
	 */
	RESTORE_COMPLETED("RestoreCompleted", OsType.IOS),

	/**
	 * Skips the Software Update Complete pane.
	 * <p>
	 * Availability: iOS 14+, macOS 26.1+
	 */
	UPDATE_COMPLETED("UpdateCompleted", OsType.IOS, OsType.MACOS),

	/**
	 * Skips the App Store pane.
	 * <p>
	 * Availability: iOS 14.3+ and macOS 11.1+
	 */
	APPSTORE("AppStore", OsType.IOS, OsType.MACOS),

	/**
	 * Skips the Safety pane.
	 * <p>
	 * Availability: iOS 16+
	 */
	SAFETY("Safety", OsType.IOS),

	/**
	 * Skips the Terms of Address pane.
	 * <p>
	 * Availability: iOS 16+, macOS 13+
	 */
	TERMS_OF_ADDRESS("TermsOfAddress", OsType.IOS, OsType.MACOS),

	/**
	 * Skips the Action Button configuration pane.
	 * <p>
	 * Availability: iOS 17+
	 */
	ACTION_BUTTON("ActionButton", OsType.IOS),

	/**
	 * Skips the Accessibility Appearance configuration pane.
	 * <p>
	 * Availability: iOS 17+
	 */
	ACCESSIBILITY_APPEARANCE("AccessibilityAppearance", OsType.IOS),

	/**
	 * Skips the Lockdown Mode pane if an Apple Account is set up.
	 * <p>
	 * Availability: iOS 17.1+ and macOS 14+
	 */
	ENABLE_LOCKDOWN_MODE("EnableLockdownMode", OsType.IOS, OsType.MACOS),

	/**
	 * Disables Siri.
	 * <p>
	 * Availability: iOS 7+, tvOS 10.2+, macOS 10.12+, visionOS 26+
	 */
	SIRI("Siri", OsType.IOS, OsType.MACOS, OsType.TVOS, OsType.VISIONOS),

	/**
	 * Skips the Camera Button pane.
	 * <p>
	 * Availability: iOS 18+
	 */
	CAMERA_BUTTON("CameraButton", OsType.IOS),

	/**
	 * Skips the Intelligence pane.
	 * <p>
	 * Availability: iOS 18+, macOS 15+, visionOS 26+
	 */
	INTELLIGENCE("Intelligence", OsType.IOS, OsType.MACOS, OsType.VISIONOS),

	/**
	 * Skips Safety and Handling pane.
	 * <p>
	 * Availability: iOS 18.4+
	 * <p>
	 * This pane isn't always skippable because it appears before the device retrieves the Cloud Configuration from the
	 * server.
	 */
	SAFETY_AND_HANDLING("SafetyAndHandling", OsType.IOS),

	/**
	 * The key to disable the FileVault Setup Assistant screen in macOS.
	 * <p>
	 * Availability: macOS 10.10+
	 */
	FILE_VAULT("FileVault", OsType.MACOS),

	/**
	 * Skips the iCloud Analytics screen.
	 * <p>
	 * Availability: macOS 10.12.4+
	 */
	ICLOUD_DIAGNOSTICS("iCloudDiagnostics", OsType.MACOS),

	/**
	 * Skips the iCloud Documents and Desktop screen in macOS.
	 * <p>
	 * Availability: macOS 10.13.4+
	 */
	ICLOUD_STORAGE("iCloudStorage", OsType.MACOS),

	/**
	 * Skips the tvOS screen about using aerial screensavers in Apple TV.
	 * <p>
	 * Availability: tvOS 10.2+
	 */
	SCREEN_SAVER("ScreenSaver", OsType.TVOS),

	/**
	 * Skips the Tap To Set Up option in Apple TV about using an iOS device to set up your Apple TV. On macOS, skips the
	 * Quickly Set Up Mac pane. This pane isn't always skippable because it appears before the device retrieves the
	 * Cloud Configuration from the server.
	 * <p>
	 * Availability: tvOS 10.2+, macOS 15.4+
	 */
	TAP_TO_SETUP("TapToSetup", OsType.MACOS, OsType.TVOS),

	/**
	 * Skips Apple TV home screen layout sync screen.
	 * <p>
	 * Availability: tvOS 11+
	 */
	TV_HOMESCREEN_SYNC("TVHomeScreenSync", OsType.TVOS),

	/**
	 * Skips the TV provider sign in screen.
	 * <p>
	 * Availability: tvOS 11+
	 */
	TV_PROVIDER_SIGNIN("TVProviderSignIn", OsType.TVOS),

	/**
	 * Skips the "Where is this Apple TV?" screen in tvOS.
	 * <p>
	 * Availability: tvOS 11.4+
	 */
	TV_ROOM("TVRoom", OsType.TVOS),

	/**
	 * Skips the Multitasking pane.
	 * <p>
	 * Availability: iOS 26+
	 */
	MULTITASKING("Multitasking", OsType.IOS),

	/**
	 * Skips the Tips pane.
	 * <p>
	 * Availability: visionOS 26+
	 */
	TIPS("Tips", OsType.VISIONOS),

	/**
	 * Skips the Liquid Glass pane.
	 * <p>
	 * Availability: iOS 27+, macOS 27+
	 */
	LIQUID_GLASS("LiquidGlass", OsType.IOS, OsType.MACOS),

	/**
	 * Skip Device Features tour pane.
	 * <p>
	 * Availability: iOS 27+
	 */
	DEVICE_FEATURES_TOUR("DeviceFeaturesTour", OsType.IOS),

	/**
	 * Skips the Siri Remote tutorial pane. Shown only when a supported Siri Remote is connected.
	 * <p>
	 * Availability: tvOS 27.3+
	 */
	REMOTE_TUTORIAL("RemoteTutorial", OsType.TVOS),

	/**
	 * Skips the "Speak Directly to Siri" pane. Skipping {@link #SIRI} also skips this pane.
	 * <p>
	 * Availability: tvOS 27.3+
	 */
	SIRI_MIC("SiriMic", OsType.TVOS),

	// ---
	;

	private final String  key;
	private final boolean isDeprecated;
	private final int     os;

	private enum OsType {
		IOS(1),
		MACOS(2),
		TVOS(4),
		VISIONOS(8);

		private final int mask;

		OsType(int mask) {
			this.mask = mask;
		}

		public int mask() {
			return mask;
		}
	}

	ProfileSkipItem(String key, boolean isDeprecated, @Nonnull OsType... os) {
		this.key = key;
		this.os = Arrays.stream(os).mapToInt(OsType::mask).sum();
		this.isDeprecated = isDeprecated;
	}

	ProfileSkipItem(String key, OsType... os) {
		this(key, false, os);
	}

	/**
	 * @return {@link ProfileSkipItem} corresponding to the specified {@code key}, wrapped in an {@link Optional}
	 */
	public static Optional<ProfileSkipItem> ofKey(@Nonnull String key) {
		for (var item : ProfileSkipItem.values()) {
			if (item.getKey().equals(key)) {
				return Optional.of(item);
			}
		}

		return Optional.empty();
	}

	@JsonValue
	public String getKey() {
		return key;
	}

	public boolean isDeprecated() {
		return isDeprecated;
	}

	public boolean isIos() {
		return (this.os & OsType.IOS.mask()) == OsType.IOS.mask();
	}

	public boolean isMacOS() {
		return (this.os & OsType.MACOS.mask()) == OsType.MACOS.mask();
	}

	public boolean isTvOS() {
		return (this.os & OsType.TVOS.mask()) == OsType.TVOS.mask();
	}

	public boolean isVisionOS() {
		return (this.os & OsType.VISIONOS.mask()) == OsType.VISIONOS.mask();
	}
}
