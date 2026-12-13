package meteorstbpatch;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MeteorStbPatch implements ModInitializer {
	public static final String MOD_ID = "meteorstbpatch";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Meteor STB Patch initialized - providing STB image resize fallback for meteor-client on LWJGL 3.3.3");
	}
}
