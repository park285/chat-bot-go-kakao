package zn;

import com.kakao.talk.bubble.scrap.UniversalScrapElementData;
import com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1072I;
import zn.b;

/* JADX INFO: compiled from: UniversalScrapDataValidator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lzn/c;", "", "<init>", "()V", "Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;", "scrapData", "Lzn/b;", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "c", "(Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;)Lzn/b;", "data", "", "b", "(Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;)Z", "a", "(Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    public static final c a = new c();

    public final boolean a(UniversalScrapElementData scrapData) {
        String tid;
        UniversalPublicData pd = scrapData.getPd();
        String va = pd != null ? pd.getVA() : null;
        if (va == null || StringsKt__StringsKt.z0(va)) {
            return true;
        }
        UniversalPublicData pd2 = scrapData.getPd();
        String sid = pd2 != null ? pd2.getSID() : null;
        if (sid == null || StringsKt__StringsKt.z0(sid)) {
            return true;
        }
        UniversalPublicData pd3 = scrapData.getPd();
        String did = pd3 != null ? pd3.getDID() : null;
        if (did == null || StringsKt__StringsKt.z0(did) || scrapData.a() == null || (tid = scrapData.getTid()) == null || StringsKt__StringsKt.z0(tid)) {
            return true;
        }
        UniversalLayoutDataDto ld = scrapData.getLd();
        return !Intrinsics.e(ld != null ? ld.getType() : null, "view");
    }

    public final boolean b(UniversalPublicData data) {
        Object objB;
        String va;
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((data == null || (va = data.getVA()) == null) ? null : C1072I.a(va));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        if (kotlinVersion != null) {
            return kotlinVersionA.a(kotlinVersion) < 0;
        }
        throw new IllegalArgumentException("Invalid version format in public data");
    }

    public final b<UniversalPublicData> c(UniversalScrapElementData scrapData) {
        UniversalPublicData pd;
        Object objB;
        if (scrapData == null || (pd = scrapData.getPd()) == null) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new b.UnsupportedData(defaultConstructorMarker, 1, defaultConstructorMarker);
        }
        try {
            Result.Companion companion = Result.D;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (a(scrapData)) {
            return new b.UnsupportedData(pd);
        }
        if (b(pd)) {
            return new b.UnsupportedVersion(pd);
        }
        objB = Result.b(Unit.a);
        return Result.e(objB) == null ? new b.Success(pd) : new b.UnsupportedData(pd);
    }
}
