package Uq;

import Yq.j;
import android.annotation.SuppressLint;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.A;
import ry0.C0984a;

/* JADX INFO: compiled from: LegacyTalkSharedPreference.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LUq/a;", "LRq/a;", "<init>", "()V", "", "", "x", "()Ljava/util/Set;", "protectedKeySet", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public final class a extends C0984a {
    public static final a g = new a();

    public a() {
        super("KakaoTalk.perferences");
    }

    @Override // ry0.C0984a
    public Set<String> x() {
        j.a aVar = j.a.a;
        return A.j(new String[]{"install_referrer", aVar.g().a(), aVar.S().a()});
    }
}
