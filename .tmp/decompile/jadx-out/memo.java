package com.kakao.talk.activity;

import Fp.AbstractC11945k;
import Fp.H;
import Fp.InterfaceC11943i;
import Fp.InterfaceC11944j;
import IZ.C13187a0;
import L00.A2;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.kakao.talk.connection.exception.ConnectValidationException;
import com.kakao.talk.manager.send.m;
import com.kakao.talk.studio.R;
import dr.EnumC28170a;
import java.util.ArrayList;
import qr.Z;
import sP.C41872g;
import sr.C42306H;

/* JADX INFO: loaded from: classes6.dex */
public class MemoChatConnectActivity extends e {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public AbstractC11945k f174132T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f174133U = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final m f174134V = new a();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Runnable f174135W = new b();

    public class a implements m {
        public a() {
        }

        @Override // com.kakao.talk.manager.send.m
        public void onCompleted(com.kakao.talk.db.model.chatlog.c cVar, long j11, Gp.e eVar) {
            Z.c(R.string.msg_share_memo_chat);
        }

        @Override // com.kakao.talk.manager.send.m
        public void onException(Throwable th2) {
            Z.c(R.string.toast_send_fail_message);
            C41872g.j(false, th2);
        }

        @Override // com.kakao.talk.manager.send.m
        public void onFailed(int i11, String str) throws InterruptedException {
            Z.c(R.string.toast_send_fail_message);
            C41872g.p(str, null, null, i11);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public final /* synthetic */ void b() {
            MemoChatConnectActivity.this.finish();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!MemoChatConnectActivity.this.f174133U && MemoChatConnectActivity.this.f174132T != null) {
                    EnumC28170a.C031.action(1).h();
                    if (MemoChatConnectActivity.this.f174132T instanceof InterfaceC11943i) {
                        ((InterfaceC11943i) MemoChatConnectActivity.this.f174132T).d(MemoChatConnectActivity.this.f174134V, "m");
                    }
                    if (MemoChatConnectActivity.this.f174132T instanceof InterfaceC11944j) {
                        ((InterfaceC11944j) MemoChatConnectActivity.this.f174132T).f(MemoChatConnectActivity.this.f174134V, "m", false);
                    }
                }
            } catch (Throwable unused) {
            }
            C13187a0.f41878a.H().postDelayed(new Runnable() { // from class: Xd.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f122581C.b();
                }
            }, 500L);
        }
    }

    @Override // com.kakao.talk.activity.d, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.kakao.talk.activity.e
    public void i5() {
        C13187a0.F().H().postDelayed(new Runnable() { // from class: Xd.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f122580C.u5();
            }
        }, 0L);
    }

    @Override // com.kakao.talk.activity.e, com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        C42306H.k();
    }

    @Override // com.kakao.talk.activity.e, com.kakao.talk.activity.d, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        intent.removeExtra("ConnectManager.ACTION_SEND_INTENT");
        try {
            H hL2 = AbstractC11945k.l(intent);
            this.f174132T = hL2;
            if (hL2 == null) {
                this.f174132T = AbstractC11945k.m(intent);
            }
            w5(getIntent());
        } catch (ConnectValidationException unused) {
        }
    }

    @Override // com.kakao.talk.activity.d, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        w5(getIntent());
    }

    public final ArrayList<Uri> t5(Intent intent) {
        if (intent == null) {
            return new ArrayList<>();
        }
        if ("android.intent.action.SEND_MULTIPLE".equals(intent.getAction())) {
            return intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
        }
        ArrayList<Uri> arrayList = new ArrayList<>();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
        if (uri != null) {
            arrayList.add(uri);
        }
        return arrayList;
    }

    public final /* synthetic */ void u5() {
        C42306H.k();
        if (A2.f57207a.d()) {
            try {
                com.kakao.talk.application.b.f182754a.j(this);
                v5();
            } catch (Exception unused) {
            }
        }
    }

    public final void v5() {
        if (t5((Intent) getIntent().getParcelableExtra("ConnectManager.ACTION_SEND_INTENT")).isEmpty()) {
            this.f174135W.run();
        } else {
            Z.c(R.string.toast_send_fail_message);
        }
    }

    public final void w5(Intent intent) {
        setIntent(intent);
    }
}
