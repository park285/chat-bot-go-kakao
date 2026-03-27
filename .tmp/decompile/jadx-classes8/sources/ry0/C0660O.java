package ry0;

import IZ.V1;
import RA.y;
import Vh.G;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.kakao.talk.activity.friend.add.byqr.AddFriendByQRActivity;
import com.kakao.talk.application.App;
import com.kakao.talk.connection.exception.ConnectValidationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import rx0.a;
import ry0.C3093Z;
import ry0.O;
import ry0.i;
import sP.s;

/* JADX INFO: renamed from: Fp.O, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrCodeAsynchronousConnectable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u000bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"LFp/O;", "LFp/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "LsP/s;", "chain", "", "a", "(Landroid/content/Context;LsP/s;)V", "", "statue", "", "serverMessage", "f", "(ILjava/lang/String;)V", "Ljava/lang/String;", "qrcodeId", "LRA/y;", "b", "LRA/y;", "findUserByQRUseCase", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0660O implements InterfaceC0661a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String qrcodeId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final y findUserByQRUseCase;

    /* JADX INFO: renamed from: Fp.O$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: QrCodeAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LFp/O$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Intent intent) {
            Intrinsics.j(intent, "intent");
            return Intrinsics.e(intent.getScheme(), "kakaotalkqrcode");
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Fp.O$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: QrCodeAsynchronousConnectable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.connection.QrCodeAsynchronousConnectable$executeAndRedirect$1", f = "QrCodeAsynchronousConnectable.kt", l = {36}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context E;
        public final /* synthetic */ s F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Context context, s sVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.E = context;
            this.F = sVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C0660O.this.new M(this.E, this.F, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                y yVar = C0660O.this.findUserByQRUseCase;
                String str = C0660O.this.qrcodeId;
                this.C = 1;
                obj = yVar.a(str, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            y.a.b bVar = (y.a) obj;
            if (bVar instanceof y.a.b) {
                y.a.b bVar2 = bVar;
                this.E.startActivity(AddFriendByQRActivity.S.a(this.E, bVar2.a(), bVar2.b()));
                this.F.q(2);
            } else if (bVar instanceof y.a.a.a) {
                y.a.a.a aVar = (y.a.a.a) bVar;
                C0660O.this.f(aVar.b(), aVar.a());
                this.F.q(1);
            } else {
                if (!(bVar instanceof y.a.a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.F.q(1);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C0660O(Intent intent) throws ConnectValidationException {
        Intrinsics.j(intent, "intent");
        this.findUserByQRUseCase = G.a(App.I.a()).z();
        Uri data = intent.getData();
        if (data != null) {
            String string = data.toString();
            Intrinsics.i(string, "toString(...)");
            if (!StringsKt__StringsKt.z0(string)) {
                String string2 = data.toString();
                Intrinsics.i(string2, "toString(...)");
                String strS = iy0.s.S(string2, "kakaotalkqrcode://", "", false, 4, (Object) null);
                if (StringsKt__StringsKt.z0(strS)) {
                    throw new ConnectValidationException(2132019376);
                }
                if (StringsKt__StringsKt.f0(strS, "://viewer", false, 2, (Object) null)) {
                    strS = strS.substring(0, StringsKt__StringsKt.w0(strS, "://viewer", 0, false, 6, (Object) null));
                    Intrinsics.i(strS, "substring(...)");
                }
                this.qrcodeId = strS;
                return;
            }
        }
        throw new ConnectValidationException(2132019376);
    }

    @Override // ry0.InterfaceC0661a
    public void a(Context context, s chain) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chain, "chain");
        i.d(V1.a(), (CoroutineContext) null, (O) null, new M(context, chain, null), 3, (Object) null);
    }

    public final void f(int statue, String serverMessage) {
        if (serverMessage == null || StringsKt__StringsKt.z0(serverMessage)) {
            serverMessage = App.I.a().getString(2132019377, Integer.valueOf(statue));
        }
        Intrinsics.g(serverMessage);
        C3093Z.h(serverMessage, 0, null, 6, null);
    }
}
