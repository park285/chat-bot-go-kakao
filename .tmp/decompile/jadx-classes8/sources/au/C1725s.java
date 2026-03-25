package au;

import androidx.lifecycle.l0;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogFragment;
import dagger.android.DispatchingAndroidInjector;

/* JADX INFO: renamed from: au.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogFragment_MembersInjector.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1725s implements Vv0.b<ExpiringMediaAlarmLogFragment> {
    public static void a(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        expiringMediaAlarmLogFragment.androidInjector = dispatchingAndroidInjector;
    }

    public static void b(ExpiringMediaAlarmLogFragment expiringMediaAlarmLogFragment, l0.c cVar) {
        expiringMediaAlarmLogFragment.viewModelFactory = cVar;
    }
}
