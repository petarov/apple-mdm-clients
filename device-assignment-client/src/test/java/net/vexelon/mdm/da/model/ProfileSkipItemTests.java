package net.vexelon.mdm.da.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import net.vexelon.mdm.shared.util.JsonUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ProfileSkipItemTests {

	@Test
	void test_os_types() {
		assertTrue(ProfileSkipItem.ANDROID.isIos());
		assertFalse(ProfileSkipItem.ANDROID.isMacOS());
		assertFalse(ProfileSkipItem.ANDROID.isTvOS());

		assertTrue(ProfileSkipItem.APPLE_ID.isIos());
		assertTrue(ProfileSkipItem.APPLE_ID.isMacOS());
		assertTrue(ProfileSkipItem.APPLE_ID.isTvOS());

		assertFalse(ProfileSkipItem.TV_ROOM.isIos());
		assertFalse(ProfileSkipItem.TV_ROOM.isMacOS());
		assertTrue(ProfileSkipItem.TV_ROOM.isTvOS());

		assertFalse(ProfileSkipItem.TIPS.isIos());
		assertTrue(ProfileSkipItem.TIPS.isVisionOS());

		assertTrue(ProfileSkipItem.ZOOM.isDeprecated());
		assertTrue(ProfileSkipItem.ZOOM.isIos());
		assertTrue(ProfileSkipItem.ZOOM.isVisionOS());
		assertFalse(ProfileSkipItem.ZOOM.isMacOS());
		assertFalse(ProfileSkipItem.ZOOM.isTvOS());

		assertTrue(ProfileSkipItem.SOFTWARE_UPDATE.isIos());
		assertTrue(ProfileSkipItem.SOFTWARE_UPDATE.isMacOS());
		assertTrue(ProfileSkipItem.SOFTWARE_UPDATE.isTvOS());
		assertTrue(ProfileSkipItem.SOFTWARE_UPDATE.isVisionOS());

		assertTrue(ProfileSkipItem.UPDATE_COMPLETED.isIos());
		assertTrue(ProfileSkipItem.UPDATE_COMPLETED.isMacOS());
		assertFalse(ProfileSkipItem.UPDATE_COMPLETED.isTvOS());
		assertFalse(ProfileSkipItem.UPDATE_COMPLETED.isVisionOS());

		assertTrue(ProfileSkipItem.WELCOME.isIos());
		assertTrue(ProfileSkipItem.WELCOME.isMacOS());
		assertTrue(ProfileSkipItem.WELCOME.isTvOS());
		assertTrue(ProfileSkipItem.WELCOME.isVisionOS());

		assertTrue(ProfileSkipItem.KEYBOARD.isIos());
		assertTrue(ProfileSkipItem.KEYBOARD.isMacOS());
		assertFalse(ProfileSkipItem.KEYBOARD.isTvOS());
		assertFalse(ProfileSkipItem.KEYBOARD.isVisionOS());

		assertFalse(ProfileSkipItem.TAP_TO_SETUP.isIos());
		assertTrue(ProfileSkipItem.TAP_TO_SETUP.isMacOS());
		assertTrue(ProfileSkipItem.TAP_TO_SETUP.isTvOS());
		assertFalse(ProfileSkipItem.TAP_TO_SETUP.isVisionOS());

		for (var item : new ProfileSkipItem[] { ProfileSkipItem.REMOTE_TUTORIAL, ProfileSkipItem.SIRI_MIC }) {
			assertFalse(item.isIos());
			assertFalse(item.isMacOS());
			assertTrue(item.isTvOS());
			assertFalse(item.isVisionOS());
		}
	}

	@Test
	void test_deprecated_skip_items() throws JsonProcessingException {
		var json = "{ \"skip_setup_items\": [\"MessagingActivationUsingPhoneNumber\", \"Zoom\", \"DisplayTone\", \"HomeButtonSensitivity\", \"UnlockWithWatch\", \"AdditionalPrivacySettings\"] }";
		var profile = JsonUtil.createObjectMapper().readValue(json, Profile.class);

		assertEquals(2, profile.skipSetupItems().size());

		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.MESSAGING_ACTIVATION_USING_PHONE_NUMBER));
		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.ZOOM));
		assertEquals(ProfileSkipItem.ZOOM,
				profile.skipSetupItems().stream().filter(ProfileSkipItem::isDeprecated).findFirst().orElseThrow());
	}

	@Test
	void test_empty_skip_items() throws JsonProcessingException {
		var profile = JsonUtil.createObjectMapper().readValue("{ \"skip_setup_items\": [] }", Profile.class);
		assertEquals(0, profile.skipSetupItems().size());

		profile = JsonUtil.createObjectMapper().readValue("{}", Profile.class);
		assertEquals(0, profile.skipSetupItems().size());
	}

	@Test
	void test_new_skip_items() throws JsonProcessingException {
		var json = "{ \"skip_setup_items\": [\"LiquidGlass\", \"AccessibilityAppearance\", \"RemoteTutorial\", \"SiriMic\"] }";
		var profile = JsonUtil.createObjectMapper().readValue(json, Profile.class);

		assertEquals(4, profile.skipSetupItems().size());

		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.ACCESSIBILITY_APPEARANCE));
		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.LIQUID_GLASS));
		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.REMOTE_TUTORIAL));
		assertTrue(profile.skipSetupItems().contains(ProfileSkipItem.SIRI_MIC));
	}
}
