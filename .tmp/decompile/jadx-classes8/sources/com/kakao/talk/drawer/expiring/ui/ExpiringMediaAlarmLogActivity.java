package com.kakao.talk.drawer.expiring.ui;

import M00.b;
import Op.c;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.kakao.talk.activity.d;
import com.kakao.talk.activity.i;
import com.kakao.talk.theme.widget.ThemeToolBar;
import dagger.android.DispatchingAndroidInjector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s50.h;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001%B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010#\u001a\u00020\u001e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogActivity;", "Lcom/kakao/talk/activity/d;", "Lcom/kakao/talk/activity/i;", "LM00/b;", "LWv0/b;", "<init>", "()V", "Ldagger/android/a;", "", "u", "()Ldagger/android/a;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Ldagger/android/DispatchingAndroidInjector;", "L", "Ldagger/android/DispatchingAndroidInjector;", "V4", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Lcom/kakao/talk/activity/i$a;", "M", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "", "N", "Z", "z0", "()Z", "clearAllOnOpen", "O", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExpiringMediaAlarmLogActivity extends d implements i, b, Wv0.b {

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int P = 8;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final boolean clearAllOnOpen = true;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaAlarmLogActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaAlarmLogActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context) {
            Intrinsics.j(context, "context");
            Intent intent = new Intent(context, (Class<?>) ExpiringMediaAlarmLogActivity.class);
            intent.addFlags(c.SECRET_CHAT_TYPE);
            return intent;
        }

        public Companion() {
        }
    }

    public void K0(Long l) {
        b.a.b(this, l);
    }

    public final DispatchingAndroidInjector<Object> V4() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.B("androidInjector");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        Wv0.a.a(this);
        super.onCreate(savedInstanceState);
        setContentView(2131559415);
        ThemeToolBar themeToolBarV4 = v4();
        if (themeToolBarV4 != null) {
            h.e(themeToolBarV4);
        }
        if (savedInstanceState == null) {
            getSupportFragmentManager().s().u(2131363958, ExpiringMediaAlarmLogFragment.INSTANCE.b()).j();
        }
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }

    public dagger.android.a<Object> u() {
        return V4();
    }

    public void u0() {
        b.a.a(this);
    }

    public void y3() {
        b.a.d(this);
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public boolean getClearAllOnOpen() {
        return this.clearAllOnOpen;
    }
}
