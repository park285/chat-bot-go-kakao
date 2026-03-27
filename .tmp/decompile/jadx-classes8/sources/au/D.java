package au;

import com.kakao.talk.drawer.expiring.ui.ExpiringMediaDetailViewActivity;
import dagger.android.DispatchingAndroidInjector;
import ry0.C2573h;

/* JADX INFO: compiled from: ExpiringMediaDetailViewActivity_MembersInjector.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D implements Vv0.b<ExpiringMediaDetailViewActivity> {
    public static void a(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        expiringMediaDetailViewActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(ExpiringMediaDetailViewActivity expiringMediaDetailViewActivity, C2573h.a aVar) {
        expiringMediaDetailViewActivity.viewModelFactory = aVar;
    }
}
