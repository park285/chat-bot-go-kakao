package Wm;

import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import com.kakao.talk.bubble.leverage.model.component.Link;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: LeverageUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "", "a", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/component/Link;)Ljava/lang/String;", "Lkotlin/Pair;", "", "b", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/component/Link;)Lkotlin/Pair;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final String a(LeverageInfo leverageInfo, Link link) {
        Intrinsics.j(leverageInfo, "leverageInfo");
        Intrinsics.j(link, "link");
        String la = link.getLa();
        if (la != null && !StringsKt__StringsKt.z0(la)) {
            return link.getLa();
        }
        String strI = leverageInfo.i();
        if (strI == null || StringsKt__StringsKt.z0(strI)) {
            return null;
        }
        return leverageInfo.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.String, java.lang.Boolean> b(com.kakao.talk.bubble.leverage.model.LeverageInfo r3, com.kakao.talk.bubble.leverage.model.component.Link r4) {
        /*
            java.lang.String r0 = "leverageInfo"
            kotlin.jvm.internal.Intrinsics.j(r3, r0)
            java.lang.String r0 = "link"
            kotlin.jvm.internal.Intrinsics.j(r4, r0)
            java.lang.String r0 = r4.getLew()
            r1 = 1
            if (r0 == 0) goto L1d
            boolean r0 = kotlin.text.StringsKt__StringsKt.z0(r0)
            if (r0 == 0) goto L18
            goto L1d
        L18:
            java.lang.String r3 = r4.getLew()
            goto L5e
        L1d:
            java.lang.String r0 = r4.getLmo()
            r2 = 0
            if (r0 == 0) goto L31
            boolean r0 = kotlin.text.StringsKt__StringsKt.z0(r0)
            if (r0 == 0) goto L2b
            goto L31
        L2b:
            java.lang.String r3 = r4.getLmo()
        L2f:
            r1 = r2
            goto L5e
        L31:
            com.kakao.talk.bubble.leverage.model.component.Link r3 = r3.getLink()
            r4 = 0
            if (r3 == 0) goto L5c
            java.lang.String r0 = r3.getLew()
            if (r0 == 0) goto L4a
            boolean r0 = kotlin.text.StringsKt__StringsKt.z0(r0)
            if (r0 == 0) goto L45
            goto L4a
        L45:
            java.lang.String r3 = r3.getLew()
            goto L5e
        L4a:
            java.lang.String r0 = r3.getLmo()
            if (r0 == 0) goto L5c
            boolean r0 = kotlin.text.StringsKt__StringsKt.z0(r0)
            if (r0 == 0) goto L57
            goto L5c
        L57:
            java.lang.String r3 = r3.getLmo()
            goto L2f
        L5c:
            r3 = r4
            goto L2f
        L5e:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r4.<init>(r3, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Wm.a.b(com.kakao.talk.bubble.leverage.model.LeverageInfo, com.kakao.talk.bubble.leverage.model.component.Link):kotlin.Pair");
    }
}
