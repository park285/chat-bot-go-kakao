package tr;

import android.R;
import android.animation.Animator;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.TypedValue;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.time.ZonedDateTime;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateChanger.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010(RE\u00105\u001a%\u0012\u0013\u0012\u00110*¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\b\u0018\u00010)j\u0004\u0018\u0001`.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010;\u001a\u0002062\u0006\u00107\u001a\u0002068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b/\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ltr/a;", "", "Landroid/widget/TextView;", "title", "<init>", "(Landroid/widget/TextView;)V", "LR40/e;", "currentMonth", "", "f", "(LR40/e;)V", "previousMonth", "k", "", "now", "", "animate", "g", "(JLR40/e;Z)V", "", "translate", "h", "(Landroid/widget/TextView;I)V", "a", "Landroid/widget/TextView;", "Ljava/text/SimpleDateFormat;", "b", "Ljava/text/SimpleDateFormat;", "titleFormatter", "c", "I", "animDelay", "d", "animDuration", "e", "Landroid/view/animation/Interpolator;", "Landroid/view/animation/Interpolator;", "interpolator", "J", "lastAnimTime", "LR40/e;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "onDateTitleChanged", "Lcom/kakao/talk/core/ui/widget/dialog/picker/OnDateTitleChangedListener;", "i", "Lkotlin/jvm/functions/Function1;", "getOnDateTitleChangedListener", "()Lkotlin/jvm/functions/Function1;", "j", "(Lkotlin/jvm/functions/Function1;)V", "onDateTitleChangedListener", "", "value", "()Ljava/lang/CharSequence;", "l", "(Ljava/lang/CharSequence;)V", "titleText", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3277a {
    public static final int k = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TextView title;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public SimpleDateFormat titleFormatter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int animDelay;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int animDuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int translate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Interpolator interpolator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long lastAnimTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public R40.e previousMonth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Function1<? super String, Unit> onDateTitleChangedListener;

    /* JADX INFO: renamed from: tr.a$b */
    /* JADX INFO: compiled from: DateChanger.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"tr/a$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "", "onAnimationCancel", "(Landroid/animation/Animator;)V", "animation", "onAnimationRepeat", "onAnimationStart", "onAnimationEnd", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Animator.AnimatorListener {
        public final /* synthetic */ CharSequence D;
        public final /* synthetic */ int E;

        public b(CharSequence charSequence, int i) {
            this.D = charSequence;
            this.E = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.j(animator, "animator");
            C3277a c3277a = C3277a.this;
            c3277a.h(c3277a.title, 0);
            C3277a.this.title.setAlpha(1.0f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.j(animator, "animator");
            C3277a.this.l(this.D);
            C3277a c3277a = C3277a.this;
            c3277a.h(c3277a.title, this.E);
            C3277a.this.title.animate().translationX(0.0f).alpha(1.0f).setDuration(C3277a.this.animDuration).setInterpolator(C3277a.this.interpolator).setListener(null).start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
        }
    }

    public C3277a(TextView textView) {
        Intrinsics.j(textView, "title");
        this.title = textView;
        this.titleFormatter = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMMy"), Locale.getDefault());
        this.interpolator = new DecelerateInterpolator(2.0f);
        Resources resources = textView.getResources();
        this.animDelay = 400;
        this.animDuration = resources.getInteger(R.integer.config_shortAnimTime) / 2;
        this.translate = (int) TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics());
    }

    public final void f(R40.e currentMonth) {
        R40.e eVar;
        ZonedDateTime zonedDateTimeC;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (currentMonth == null) {
            return;
        }
        if (TextUtils.isEmpty(i()) || jCurrentTimeMillis - this.lastAnimTime < this.animDelay) {
            g(jCurrentTimeMillis, currentMonth, false);
        }
        if (Intrinsics.e(currentMonth, this.previousMonth)) {
            return;
        }
        R40.e eVar2 = this.previousMonth;
        if (eVar2 == null || !eVar2.q(currentMonth) || (eVar = this.previousMonth) == null || (zonedDateTimeC = eVar.c()) == null || currentMonth.c().getYear() != zonedDateTimeC.getYear()) {
            g(jCurrentTimeMillis, currentMonth, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(long r3, R40.e r5, boolean r6) {
        /*
            r2 = this;
            android.widget.TextView r0 = r2.title
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.cancel()
            android.widget.TextView r0 = r2.title
            r1 = 0
            r2.h(r0, r1)
            android.widget.TextView r0 = r2.title
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            r2.lastAnimTime = r3
            android.widget.TextView r3 = r2.title
            android.content.Context r3 = r3.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.i(r3, r4)
            java.text.SimpleDateFormat r4 = r2.titleFormatter
            java.lang.CharSequence r3 = r5.a(r3, r4)
            if (r6 != 0) goto L2f
            r2.l(r3)
            goto L6b
        L2f:
            int r4 = r2.translate
            R40.e r6 = r2.previousMonth
            if (r6 == 0) goto L3d
            boolean r6 = r6.o(r5)
            r0 = 1
            if (r6 != r0) goto L3d
            goto L3e
        L3d:
            r0 = -1
        L3e:
            int r4 = r4 * r0
            android.widget.TextView r6 = r2.title
            android.view.ViewPropertyAnimator r6 = r6.animate()
            float r0 = (float) r4
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = r0 * r1
            android.view.ViewPropertyAnimator r6 = r6.translationX(r0)
            r0 = 0
            android.view.ViewPropertyAnimator r6 = r6.alpha(r0)
            int r0 = r2.animDuration
            long r0 = (long) r0
            android.view.ViewPropertyAnimator r6 = r6.setDuration(r0)
            android.view.animation.Interpolator r0 = r2.interpolator
            android.view.ViewPropertyAnimator r6 = r6.setInterpolator(r0)
            tr.a$b r0 = new tr.a$b
            r0.<init>(r3, r4)
            android.view.ViewPropertyAnimator r3 = r6.setListener(r0)
            r3.start()
        L6b:
            r2.previousMonth = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tr.C3277a.g(long, R40.e, boolean):void");
    }

    public final void h(TextView title, int translate) {
        title.setTranslationX(translate);
    }

    public final CharSequence i() {
        CharSequence text = this.title.getText();
        Intrinsics.i(text, "getText(...)");
        return text;
    }

    public final void j(Function1<? super String, Unit> function1) {
        this.onDateTitleChangedListener = function1;
    }

    public final void k(R40.e previousMonth) {
        this.previousMonth = previousMonth;
    }

    public final void l(CharSequence charSequence) {
        this.title.setText(charSequence);
        Function1<? super String, Unit> function1 = this.onDateTitleChangedListener;
        if (function1 != null) {
            function1.invoke(charSequence.toString());
        }
    }
}
