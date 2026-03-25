package com.kakao.talk.calendar.appwidget;

import BM.g;
import android.content.Intent;
import android.os.Bundle;
import com.kakao.talk.activity.d;
import com.kakao.talk.activity.i;
import com.kakao.talk.calendar.appwidget.CalendarWidgetConfigure;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import yM.t;

/* JADX INFO: compiled from: CalendarWidgetConfigure.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/calendar/appwidget/CalendarWidgetConfigure;", "Lcom/kakao/talk/activity/d;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "outState", "onSaveInstanceState", "onRestoreInstanceState", "onStop", "onPause", "LBM/g;", "L", "Lkotlin/Lazy;", "W4", "()LBM/g;", "widgetConfigureHelper", "Lcom/kakao/talk/activity/i$a;", "M", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CalendarWidgetConfigure extends d implements i {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Lazy widgetConfigureHelper = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dn.b
        public final Object invoke() {
            return CalendarWidgetConfigure.X4();
        }
    });

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    public static final g X4() {
        return t.A().newWidgetConfigureHelper();
    }

    public final g W4() {
        return (g) this.widgetConfigureHelper.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        B4();
        setResult(0);
        W4().h(this);
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.j(intent, "intent");
        super.onNewIntent(intent);
        W4().g(this, intent);
    }

    public void onPause() {
        W4().onPause();
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.j(savedInstanceState, "savedInstanceState");
        super/*android.app.Activity*/.onRestoreInstanceState(savedInstanceState);
        W4().i(savedInstanceState);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.j(outState, "outState");
        super.onSaveInstanceState(outState);
        W4().f(outState);
    }

    public void onStop() {
        W4().b();
        super.onStop();
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }
}
