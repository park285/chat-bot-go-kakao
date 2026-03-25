package ry0;

import java.util.Set;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import ry0.C1072I;
import ry0.InterfaceC1137e;

/* JADX INFO: renamed from: Vp.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Feature.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LVp/e$b;", "target", "", "allType", "", "featureFlagsIgnoreServer", "Lkotlin/KotlinVersion;", "featureFlagsVersion", "b", "(LVp/e$b;Ljava/util/Set;ZLkotlin/KotlinVersion;)Z", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1143h {
    public static final boolean b(InterfaceC1137e.b bVar, Set<? extends InterfaceC1137e.b> set, boolean z, KotlinVersion kotlinVersion) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(C1072I.a(bVar.getVersionString()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion2 = new KotlinVersion(0, 0, 0);
        if (Result.g(objB)) {
            objB = kotlinVersion2;
        }
        return (z || ((KotlinVersion) objB).a(kotlinVersion) <= 0) ? set.contains(bVar) : bVar.getDefaultValue();
    }
}
