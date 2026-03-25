package Z80;

import com.kakao.tiara.data.Meta;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import su0.b;

/* JADX INFO: compiled from: SameCiDialogTiaraTracker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LZ80/j;", "LZ80/q;", "LZ80/i;", "<init>", "()V", "", "message", "errorCode", "", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j extends q implements i {
    public j() {
        super("registered_account_deactivate_loading");
    }

    @Override // Z80.i
    public void j(String message, String errorCode) {
        Intrinsics.j(message, "message");
        Intrinsics.j(errorCode, "errorCode");
        su0.b bVar = new su0.b();
        bVar.s(su0.j.a(this));
        bVar.w(b.f.EVENT);
        bVar.r("얼럿");
        bVar.o(v.f(TuplesKt.a("number_of_accounts", l.a.a())));
        Meta.Builder builder = new Meta.Builder();
        builder.name(message);
        builder.id(errorCode);
        bVar.p(builder.build());
        track(bVar);
    }
}
