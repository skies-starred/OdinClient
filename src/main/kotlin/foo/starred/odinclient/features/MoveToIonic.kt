package foo.starred.odinclient.features

import com.odtheking.odin.clickgui.settings.impl.ActionSetting
import com.odtheking.odin.features.Module
import foo.starred.kontext.abstraction.client.impl.MinecraftClient
import foo.starred.odinclient.api.category.OdinClientCategory

object MoveToIonic : Module(
    name = "!!!!!!!!!! Move to Ionic !!!!!!!!!!",
    description = "You should move to using Ionic! OdinClient will only get bug fixes and compatibility updates.",
    category = OdinClientCategory.CHEATS,
    toggled = true
) {
    private val click by ActionSetting("Open Github", desc = "Opens Ionic's GitHub Page") {
        MinecraftClient.url("https://github.com/skies-starred/Ionic")
    }
}
