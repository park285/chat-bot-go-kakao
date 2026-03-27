package ry0;

import android.net.Uri;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import com.kakao.tv.sis.KakaoTVSis;
import com.kakao.tv.sis.event.FloatingEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONException;
import org.json.JSONObject;
import rx0.a;
import ry0.C0710j;
import ry0.O;
import uy0.B;
import uy0.G;
import uy0.I;
import uy0.i;

/* JADX INFO: renamed from: vp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceLiveViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010%\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020!j\b\u0012\u0004\u0012\u00020\u0012`\"0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R3\u0010\u0013\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020!j\b\u0012\u0004\u0012\u00020\u0012`\"0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lvp/b;", "Landroidx/lifecycle/i0;", "", "<init>", "()V", "Lcom/kakao/tv/sis/event/FloatingEvent;", "floatingEvent", "", "f2", "(Lcom/kakao/tv/sis/event/FloatingEvent;)V", "Lvp/k;", "pipInfoData", "b2", "(Lvp/k;)V", "", "url", "c2", "(Ljava/lang/String;)V", "Lvp/a;", "viewEvent", "data", "h2", "(Lvp/a;Ljava/lang/Object;)V", "Landroid/net/Uri;", "uri", "", "g2", "(Landroid/net/Uri;)Z", "display", "Lorg/json/JSONObject;", "d2", "(Z)Lorg/json/JSONObject;", "Luy0/B;", "Lkotlin/Pair;", "Lcom/kakao/talk/commerce/ui/live/ViewEventType;", "C", "Luy0/B;", "_viewEvent", "Luy0/G;", "D", "Luy0/G;", "e2", "()Luy0/G;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3293b extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final B<Pair<EnumC3292a, Object>> _viewEvent;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final G<Pair<EnumC3292a, Object>> viewEvent;

    /* JADX INFO: renamed from: vp.b$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: CommerceLiveViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.commerce.ui.live.CommerceLiveViewModel$sendViewEvent$1", f = "CommerceLiveViewModel.kt", l = {27}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ EnumC3292a E;
        public final /* synthetic */ Object F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(EnumC3292a enumC3292a, Object obj, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = enumC3292a;
            this.F = obj;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3293b.this.new M(this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = C3293b.this._viewEvent;
                Pair pairA = TuplesKt.a(this.E, this.F);
                this.C = 1;
                if (b.emit(pairA, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C3293b() {
        B<Pair<EnumC3292a, Object>> b = I.b(0, 0, (ty0.a) null, 7, (Object) null);
        this._viewEvent = b;
        this.viewEvent = i.c(b);
    }

    public void b2(PipInfoData pipInfoData) {
        Intrinsics.j(pipInfoData, "pipInfoData");
        h2(EnumC3292a.EMIT_PIP_INFO, pipInfoData);
    }

    public final void c2(String url) {
        JSONObject jSONObjectD2;
        if (!g2(url != null ? Uri.parse(url) : null) || (jSONObjectD2 = d2(KakaoTVSis.l())) == null) {
            return;
        }
        b2(new PipInfoData(null, jSONObjectD2, 1, null));
    }

    public final JSONObject d2(boolean display) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("display", display);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final G<Pair<EnumC3292a, Object>> e2() {
        return this.viewEvent;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void f2(FloatingEvent floatingEvent) throws NoWhenBranchMatchedException {
        Intrinsics.j(floatingEvent, "floatingEvent");
        if (Intrinsics.e(floatingEvent, FloatingEvent.PrepareComplete.a)) {
            JSONObject jSONObjectD2 = d2(true);
            if (jSONObjectD2 == null) {
                return;
            }
            b2(new PipInfoData(null, jSONObjectD2, 1, null));
            return;
        }
        if (floatingEvent instanceof FloatingEvent.Closed) {
            JSONObject jSONObjectD22 = d2(false);
            if (jSONObjectD22 == null) {
                return;
            }
            b2(new PipInfoData(null, jSONObjectD22, 1, null));
            return;
        }
        if (Intrinsics.e(floatingEvent, FloatingEvent.Error.a)) {
            JSONObject jSONObjectD23 = d2(true);
            if (jSONObjectD23 == null) {
                return;
            }
            b2(new PipInfoData(null, jSONObjectD23, 1, null));
            return;
        }
        if (!Intrinsics.e(floatingEvent, FloatingEvent.PrepareStart.a) && !Intrinsics.e(floatingEvent, FloatingEvent.Play.a) && !Intrinsics.e(floatingEvent, FloatingEvent.Pause.a) && !Intrinsics.e(floatingEvent, FloatingEvent.Complete.a)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean g2(Uri uri) {
        if (Intrinsics.e(uri != null ? uri.getHost() : null, C0710j.e1)) {
            return true;
        }
        if (Intrinsics.e(uri != null ? uri.getHost() : null, C0710j.S)) {
            return true;
        }
        return Intrinsics.e(uri != null ? uri.getHost() : null, C0710j.b1);
    }

    public final void h2(EnumC3292a viewEvent, Object data) {
        i.d(j0.a(this), (CoroutineContext) null, (O) null, new M(viewEvent, data, null), 3, (Object) null);
    }
}
