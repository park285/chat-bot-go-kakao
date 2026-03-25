package au;

import androidx.lifecycle.l0;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity;
import dagger.android.DispatchingAndroidInjector;

/* JADX INFO: renamed from: au.M, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaMenuActivity_MembersInjector.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1706M implements Vv0.b<ExpiringMediaMenuActivity> {
    public static void a(ExpiringMediaMenuActivity expiringMediaMenuActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        expiringMediaMenuActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(ExpiringMediaMenuActivity expiringMediaMenuActivity, l0.c cVar) {
        expiringMediaMenuActivity.viewModelFactory = cVar;
    }
}
