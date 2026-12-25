package app.grapheneos.gmscompat.configui.gdialer

import android.app.compat.gms.GDialerPackageFlag
import android.content.pm.ApplicationInfo
import android.ext.PackageId
import androidx.preference.PreferenceScreen
import app.grapheneos.gmscompat.BaseCollapsingToolbarFragment
import app.grapheneos.gmscompat.R
import app.grapheneos.gmscompat.configui.BaseGosConfigFragment
import app.grapheneos.gmscompat.configui.addCategory
import app.grapheneos.gmscompat.configui.addPref

class GDialerConfigWrapperFragment : BaseCollapsingToolbarFragment() {
    override fun createPreferenceFragment() = GDialerConfigFragment()
}

class GDialerConfigFragment : BaseGosConfigFragment(
    configuringPkgName = PackageId.G_DIALER_NAME,
    titleStringRes = R.string.google_phone
) {
    override fun configurePreferenceScreen(screen: PreferenceScreen) {
        screen.addCategory(R.string.permissions_category).apply {
            addPkgFlagPerm(
                this, GDialerPackageFlag.GRANT_CAPTURE_AUDIO_OUTPUT_PERM,
                R.string.gdialer_capture_audio_perm_title,
                R.string.gdialer_capture_audio_perm_confirm,
                R.string.gdialer_capture_audio_perm_summary,
            )
            addPkgFlagPerm(
                this, GDialerPackageFlag.GRANT_PERMS_FOR_CALL_SCREEN,
                R.string.gdialer_call_screen_perms_title,
                R.string.gdialer_call_screen_perms_confirm,
                R.string.gdialer_call_screen_perms_summary,
            )

            addPref(getText(R.string.gdialer_app_info_title)).apply {
                setSummary(R.string.gdialer_app_info_summary)
                intent = createAppInfoIntent(configuringPkgName)
            }
        }

        screen.addCategory(R.string.optional_deps_category).apply {
            // provides on-device speech recognition
            addAppDependencyPref(PackageId.G_TEXT_TO_SPEECH_NAME, R.string.speech_services_app)
        }
    }

    override fun updateNonPkgStateUi(applicationInfo: ApplicationInfo) {}
}
