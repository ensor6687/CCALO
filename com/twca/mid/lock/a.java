package com.twca.mid.lock;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import com.twca.mid.core.d;
import com.twca.twid.core.R;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class a extends Fragment implements c {

    /* renamed from: a, reason: collision with root package name */
    public d<com.twca.mid.core.c, Void> f75a;
    public Activity b;

    @Override // com.twca.mid.lock.c
    public final void a(Activity activity, d<com.twca.mid.core.c, Void> dVar) {
        this.b = activity;
        FragmentManager fragmentManager = activity.getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        a aVar = (a) fragmentManager.findFragmentByTag("ILIKETOMOVEITMOVEIT");
        if (aVar != null) {
            fragmentTransactionBeginTransaction.remove(aVar);
        }
        this.f75a = dVar;
        fragmentTransactionBeginTransaction.add(this, "ILIKETOMOVEITMOVEIT").commitNow();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        d<com.twca.mid.core.c, Void> dVar;
        com.twca.mid.core.c cVar;
        super.onActivityResult(i, i2, intent);
        try {
            if (i2 == -1) {
                dVar = this.f75a;
                cVar = com.twca.mid.core.c.SUCCESS;
            } else {
                dVar = this.f75a;
                cVar = com.twca.mid.core.c.MID_CANCEL_INTERVENTION_ERR;
            }
            dVar.apply(cVar);
        } catch (Exception e) {
            com.twca.mid.core.b.b("sth wrong: " + e.toString());
            Toast.makeText(getActivity(), com.twca.mid.core.c.ENV_KEYGUARD_SERVICE_ERR.a().concat(": 裝置確認失敗，請再重試一次。"), 1).show();
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (bundle == null || !bundle.getBoolean("midUnlockScreenCreated", false)) {
            KeyguardManager keyguardManager = (KeyguardManager) getActivity().getSystemService("keyguard");
            if (keyguardManager == null) {
                com.twca.mid.core.b.b("cannot get keyguard service");
                this.f75a.apply(com.twca.mid.core.c.a(com.twca.mid.core.c.ENV_KEYGUARD_SERVICE_ERR));
            } else {
                Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(this.b.getString(R.string.devicelock_title), this.b.getString(R.string.digitslock_msg));
                if (intentCreateConfirmDeviceCredentialIntent != null) {
                    startActivityForResult(intentCreateConfirmDeviceCredentialIntent, 54321);
                }
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("midUnlockScreenCreated", true);
        super.onSaveInstanceState(bundle);
    }
}
