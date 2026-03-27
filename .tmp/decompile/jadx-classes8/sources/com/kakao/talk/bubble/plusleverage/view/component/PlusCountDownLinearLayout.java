package com.kakao.talk.bubble.plusleverage.view.component;

import Tp.a;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.kakao.talk.activity.browser.BizInAppBrowserActivity;
import com.kakao.talk.bubble.plusleverage.view.component.PlusCountDownLinearLayout;
import eA.M;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.b;
import org.greenrobot.eventbus.ThreadMode;
import ry0.EnumC1925a;
import s50.h;
import tA0.l;

/* JADX INFO: compiled from: PlusCountDownLinearLayout.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010\u0017J\u001b\u0010\"\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0 ¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b+\u0010,J#\u0010/\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00072\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b/\u00100R#\u00107\u001a\n 2*\u0004\u0018\u000101018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0016\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR#\u0010G\u001a\n 2*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00104\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownLinearLayout;", "Landroid/widget/LinearLayout;", "LTp/a$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "o", "()V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", "chatLogId", "setChatLogId", "(Ljava/lang/Long;)V", "", "messageId", "setMessageId", "(Ljava/lang/String;)V", "pfId", "setPfId", "countdownDurationMillis", "setDuration", "Lkotlin/Function0;", "action", "l", "(Lkotlin/jvm/functions/Function0;)V", "sendClickLog", "Lif/a;", "autoLandingData", "m", "(Lkotlin/jvm/functions/Function0;Lif/a;)V", "LeA/M;", "event", "onEvent", "(LeA/M;)V", "actionId", "r", "p", "(ILjava/lang/String;)V", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "C", "Lkotlin/Lazy;", "getCountdownAnimator", "()Landroid/animation/ValueAnimator;", "countdownAnimator", "D", "Ljava/lang/Long;", "E", "Ljava/lang/String;", "F", "G", "J", "", "H", "Z", "isCountdownCanceled", "Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownIcon;", "I", "getCountDownIcon", "()Lcom/kakao/talk/bubble/plusleverage/view/component/PlusCountDownIcon;", "countDownIcon", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusCountDownLinearLayout extends LinearLayout implements a.b {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Lazy countdownAnimator;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Long chatLogId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public String messageId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public String pfId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public long countdownDurationMillis;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isCountdownCanceled;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Lazy countDownIcon;

    /* JADX INFO: compiled from: PlusCountDownLinearLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/component/PlusCountDownLinearLayout$a", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Animator.AnimatorListener {
        public final /* synthetic */ Function0<Unit> D;

        public a(Function0<Unit> function0) {
            this.D = function0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
            PlusCountDownLinearLayout.this.isCountdownCanceled = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            PlusCountDownIcon countDownIcon = PlusCountDownLinearLayout.this.getCountDownIcon();
            Intrinsics.i(countDownIcon, "access$getCountDownIcon(...)");
            h.e(countDownIcon);
            if (PlusCountDownLinearLayout.this.isCountdownCanceled) {
                return;
            }
            this.D.invoke();
            PlusCountDownLinearLayout.this.p(54, "al");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
            PlusCountDownIcon countDownIcon = PlusCountDownLinearLayout.this.getCountDownIcon();
            Intrinsics.i(countDownIcon, "access$getCountDownIcon(...)");
            h.o(countDownIcon);
            PlusCountDownLinearLayout.this.isCountdownCanceled = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusCountDownLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlusCountDownIcon getCountDownIcon() {
        return (PlusCountDownIcon) this.countDownIcon.getValue();
    }

    private final ValueAnimator getCountdownAnimator() {
        return (ValueAnimator) this.countdownAnimator.getValue();
    }

    public static final PlusCountDownIcon i(PlusCountDownLinearLayout plusCountDownLinearLayout) {
        return (PlusCountDownIcon) plusCountDownLinearLayout.findViewById(2131363026);
    }

    public static final ValueAnimator j(final PlusCountDownLinearLayout plusCountDownLinearLayout) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 360);
        valueAnimatorOfInt.setRepeatMode(1);
        valueAnimatorOfInt.setDuration(1000L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlusCountDownLinearLayout.k(this.C, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void k(PlusCountDownLinearLayout plusCountDownLinearLayout, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "it");
        PlusCountDownIcon countDownIcon = plusCountDownLinearLayout.getCountDownIcon();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        countDownIcon.c(((Integer) animatedValue).intValue());
    }

    public static final void n(Function0 function0, PlusCountDownLinearLayout plusCountDownLinearLayout, if.a aVar, View view) {
        function0.invoke();
        Tp.a.a.b(new M(7, plusCountDownLinearLayout.chatLogId, "cl"));
        Context context = plusCountDownLinearLayout.getContext();
        BizInAppBrowserActivity.a aVar2 = BizInAppBrowserActivity.V1;
        Context context2 = plusCountDownLinearLayout.getContext();
        Intrinsics.i(context2, "getContext(...)");
        context.startActivity(aVar2.b(context2, aVar, "cl"));
    }

    private final void o() {
        if (getCountdownAnimator().isRunning() || this.countdownDurationMillis < 0) {
            return;
        }
        q(this, 53, null, 2, null);
        getCountDownIcon().setCountDownTime(this.countdownDurationMillis);
        getCountdownAnimator().setRepeatCount(b.h((int) (this.countdownDurationMillis / ((long) 1000)), 1) - 1);
        getCountdownAnimator().start();
    }

    public static /* synthetic */ void q(PlusCountDownLinearLayout plusCountDownLinearLayout, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        plusCountDownLinearLayout.p(i, str);
    }

    public final void l(Function0<Unit> action) {
        Intrinsics.j(action, "action");
        getCountdownAnimator().removeAllListeners();
        getCountdownAnimator().addListener(new a(action));
    }

    public final void m(final Function0<Unit> sendClickLog, final if.a autoLandingData) {
        Intrinsics.j(sendClickLog, "sendClickLog");
        Intrinsics.j(autoLandingData, "autoLandingData");
        setOnClickListener(new View.OnClickListener() { // from class: in.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlusCountDownLinearLayout.n(sendClickLog, this, autoLandingData, view);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Tp.a.i(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        getCountdownAnimator().cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Tp.a.k(this);
        super.onDetachedFromWindow();
    }

    @l(threadMode = ThreadMode.MAIN)
    public final void onEvent(M event) {
        Intrinsics.j(event, "event");
        int type = event.getType();
        if (type != 6) {
            if (type != 7) {
                return;
            }
            if ((Intrinsics.e(this.chatLogId, event.getChatLogId()) || event.getChatLogId() == null) && getCountdownAnimator().isRunning()) {
                getCountdownAnimator().cancel();
                Object any = event.getAny();
                String str = any instanceof String ? (String) any : null;
                if (str == null) {
                    str = "etc";
                }
                p(54, str);
                return;
            }
            return;
        }
        Long chatLogId = event.getChatLogId();
        long jLongValue = chatLogId != null ? chatLogId.longValue() : 0L;
        Long l = this.chatLogId;
        if (l != null && l.longValue() == jLongValue && !this.isCountdownCanceled) {
            o();
        }
        Long l2 = this.chatLogId;
        if (l2 == null || l2.longValue() >= jLongValue) {
            return;
        }
        getCountdownAnimator().cancel();
    }

    public final void p(int actionId, String r) {
        if (this.pfId == null || this.messageId == null) {
            return;
        }
        EnumC1925a.C038.action(actionId).e("pfid", this.pfId).e("mid", this.messageId).e("r", r).h();
    }

    public final void setChatLogId(Long chatLogId) {
        this.chatLogId = chatLogId;
    }

    public final void setDuration(Long countdownDurationMillis) {
        if (countdownDurationMillis != null) {
            this.countdownDurationMillis = countdownDurationMillis.longValue();
        }
    }

    public final void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public final void setPfId(String pfId) {
        this.pfId = pfId;
    }

    public /* synthetic */ PlusCountDownLinearLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusCountDownLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.j(context, "context");
        this.countdownAnimator = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.g
            public final Object invoke() {
                return PlusCountDownLinearLayout.j(this.C);
            }
        });
        this.countdownDurationMillis = -1L;
        this.countDownIcon = LazyKt__LazyJVMKt.b(new Function0() { // from class: in.h
            public final Object invoke() {
                return PlusCountDownLinearLayout.i(this.C);
            }
        });
    }
}
