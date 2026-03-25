package au;

import com.kakao.talk.drawer.expiring.ui.ExpiringMediaActivity;
import dagger.android.DispatchingAndroidInjector;
import ry0.C2576k;

/* JADX INFO: renamed from: au.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaActivity_MembersInjector.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1715g implements Vv0.b<ExpiringMediaActivity> {
    public static void a(ExpiringMediaActivity expiringMediaActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        expiringMediaActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(ExpiringMediaActivity expiringMediaActivity, C2576k.b bVar) {
        expiringMediaActivity.viewModelFactory = bVar;
    }
}
