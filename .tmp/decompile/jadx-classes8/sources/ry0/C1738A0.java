package ry0;

import K1.v;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.p0;
import androidx.compose.ui.d;
import j2.r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import s50.h;

/* JADX INFO: renamed from: bu.A0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaThumbnailCell.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0011²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "Landroid/net/Uri;", "thumbnailUri", "", "isExpired", "hasThumbnailFile", "Lkotlin/Function0;", "", "onClick", "onLongClick", "f", "(Landroidx/compose/ui/d;Landroid/net/Uri;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Lj2/r;", "parentSize", "Landroid/widget/ImageView;", "imageView", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1738A0 {

    /* JADX INFO: renamed from: bu.A0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaThumbnailCell.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaThumbnailCellKt$ExpiringMediaThumbnailCell$3$2$1", f = "ExpiringMediaThumbnailCell.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Uri D;
        public final /* synthetic */ p0<r> E;
        public final /* synthetic */ p0<ImageView> F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Uri uri, p0<r> p0Var, p0<ImageView> p0Var2, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = uri;
            this.E = p0Var;
            this.F = p0Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (r.g(C1738A0.m(this.E)) > 0 && r.f(C1738A0.m(this.E)) > 0 && C1738A0.k(this.F) != null) {
                Do.a.b().k(this.D).a().r(2131099885).p().t(r.g(C1738A0.m(this.E)), r.f(C1738A0.m(this.E))).m(C1738A0.k(this.F));
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(androidx.compose.ui.d r36, final android.net.Uri r37, boolean r38, boolean r39, kotlin.jvm.functions.Function0<kotlin.Unit> r40, kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.l r42, final int r43, final int r44) {
        /*
            Method dump skipped, instruction units count: 946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1738A0.f(androidx.compose.ui.d, android.net.Uri, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit g() {
        return Unit.a;
    }

    public static final void h(p0<ImageView> p0Var, ImageView imageView) {
        p0Var.setValue(imageView);
    }

    public static final ImageView i(Function0 function0, final Function0 function02, p0 p0Var, Context context) {
        Intrinsics.j(context, "context");
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        h.m(imageView, 0L, new Function1() { // from class: bu.z0
            public final Object invoke(Object obj) {
                return C1738A0.j(function02, (View) obj);
            }
        }, 1, (Object) null);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        h(p0Var, imageView);
        return imageView;
    }

    public static final Unit j(Function0 function0, View view) {
        Intrinsics.j(view, "it");
        function0.invoke();
        return Unit.a;
    }

    public static final ImageView k(p0<ImageView> p0Var) {
        return (ImageView) p0Var.getValue();
    }

    public static final Unit l(d dVar, Uri uri, boolean z, boolean z2, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        f(dVar, uri, z, z2, function0, function02, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final long m(p0<r> p0Var) {
        return ((r) p0Var.getValue()).j();
    }

    public static final void n(p0<r> p0Var, long j) {
        p0Var.setValue(r.b(j));
    }

    public static final Unit o(p0 p0Var, v vVar) {
        Intrinsics.j(vVar, "it");
        n(p0Var, vVar.a());
        return Unit.a;
    }
}
