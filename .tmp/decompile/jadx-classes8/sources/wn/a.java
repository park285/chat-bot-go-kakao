package wn;

import IZ.a2;
import com.kakao.talk.bubble.universal.data.model.UniversalButtonData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: UniversalButtonData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;", "", "a", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;)Ljava/lang/String;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final String a(UniversalButtonData universalButtonData) {
        String darkSrc;
        Intrinsics.j(universalButtonData, "<this>");
        boolean zC0 = a2.m.c().c0();
        String src = universalButtonData.getSrc();
        return (src == null || StringsKt__StringsKt.z0(src) || !zC0 || (darkSrc = universalButtonData.getDarkSrc()) == null || StringsKt__StringsKt.z0(darkSrc)) ? universalButtonData.getSrc() : universalButtonData.getDarkSrc();
    }
}
