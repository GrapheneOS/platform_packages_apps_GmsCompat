package app.grapheneos.gmscompat

import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.createGraph
import androidx.navigation.fragment.fragment
import app.grapheneos.gmscompat.configui.aauto.AndroidAutoConfigWrapperFragment
import app.grapheneos.gmscompat.configui.gdialer.GDialerConfigWrapperFragment
import app.grapheneos.gmscompat.configui.gmscore.GmsCoreConfigWrapperFragment

object GmsCompatNavGraph {
    fun create(controller: NavController): NavGraph {
        val ctx = App.ctx()
        return controller.createGraph(startDestination = NavRoute.Main) {
            fragment<MainWrapperFragment, NavRoute.Main> {
                label = ctx.getString(R.string.activity_name)
            }
            fragment<AndroidAutoConfigWrapperFragment, NavRoute.AndroidAutoConfig> {
                label = ctx.getString(R.string.android_auto)
            }
            fragment<GDialerConfigWrapperFragment, NavRoute.GDialerConfig> {
                label = ctx.getString(R.string.google_phone)
            }
            fragment<GmsCoreConfigWrapperFragment, NavRoute.PlayServicesConfig> {
                label = ctx.getString(R.string.gmscore_settings)
            }
        }
    }
}
