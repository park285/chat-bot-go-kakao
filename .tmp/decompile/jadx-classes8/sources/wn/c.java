package wn;

import IZ.a2;
import com.kakao.talk.bubble.universal.data.model.UniversalButtonData;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.bubble.universal.data.model.UniversalTextListData;
import com.kakao.talk.bubble.universal.data.model.UniversalTrackingData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: UniversalContentData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwn/b;", "", "a", "(Lwn/b;)Ljava/lang/String;", "layoutValue", "b", "(Lwn/b;Lwn/b;)Lwn/b;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final String a(UniversalContentData universalContentData) {
        String darkSrc;
        Intrinsics.j(universalContentData, "<this>");
        boolean zC0 = a2.m.c().c0();
        String src = universalContentData.getSrc();
        return (src == null || StringsKt__StringsKt.z0(src) || !zC0 || (darkSrc = universalContentData.getDarkSrc()) == null || StringsKt__StringsKt.z0(darkSrc)) ? universalContentData.getSrc() : universalContentData.getDarkSrc();
    }

    public static final UniversalContentData b(UniversalContentData universalContentData, UniversalContentData universalContentData2) {
        if (universalContentData2 == null) {
            return universalContentData;
        }
        if (universalContentData == null) {
            return universalContentData2;
        }
        Boolean markdown = universalContentData2.getMarkdown();
        boolean zBooleanValue = (markdown == null && (markdown = universalContentData.getMarkdown()) == null) ? false : markdown.booleanValue();
        Boolean linkify = universalContentData2.getLinkify();
        boolean zBooleanValue2 = (linkify == null && (linkify = universalContentData.getLinkify()) == null) ? false : linkify.booleanValue();
        Boolean search = universalContentData2.getSearch();
        boolean zBooleanValue3 = (search == null && (search = universalContentData.getSearch()) == null) ? false : search.booleanValue();
        String txt = universalContentData2.getTxt();
        if (txt == null) {
            txt = universalContentData.getTxt();
        }
        String str = txt;
        String txtId = universalContentData2.getTxtId();
        if (txtId == null) {
            txtId = universalContentData.getTxtId();
        }
        String str2 = txtId;
        String src = universalContentData2.getSrc();
        if (src == null) {
            src = universalContentData.getSrc();
        }
        String str3 = src;
        String darkSrc = universalContentData2.getDarkSrc();
        if (darkSrc == null) {
            darkSrc = universalContentData.getDarkSrc();
        }
        String str4 = darkSrc;
        String srcId = universalContentData2.getSrcId();
        if (srcId == null) {
            srcId = universalContentData.getSrcId();
        }
        String str5 = srcId;
        String usrId = universalContentData2.getUsrId();
        if (usrId == null) {
            usrId = universalContentData.getUsrId();
        }
        String str6 = usrId;
        UniversalLinkData link = universalContentData2.getLink();
        if (link == null) {
            link = universalContentData.getLink();
        }
        UniversalLinkData universalLinkData = link;
        String alt = universalContentData2.getAlt();
        if (alt == null) {
            alt = universalContentData.getAlt();
        }
        String str7 = alt;
        Integer direction = universalContentData2.getDirection();
        if (direction == null) {
            direction = universalContentData.getDirection();
        }
        Integer num = direction;
        List<UniversalTextListData> listJ = universalContentData2.j();
        if (listJ == null) {
            listJ = universalContentData.j();
        }
        List<UniversalTextListData> list = listJ;
        List<UniversalButtonData> listD = universalContentData2.d();
        if (listD == null) {
            listD = universalContentData.d();
        }
        List<UniversalButtonData> list2 = listD;
        String thumb = universalContentData2.getThumb();
        if (thumb == null) {
            thumb = universalContentData.getThumb();
        }
        String str8 = thumb;
        UniversalTrackingData tracking = universalContentData2.getTracking();
        if (tracking == null) {
            tracking = universalContentData.getTracking();
        }
        UniversalTrackingData universalTrackingData = tracking;
        Float repeat = universalContentData2.getRepeat();
        if (repeat == null) {
            repeat = universalContentData.getRepeat();
        }
        return UniversalContentData.b(universalContentData2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), Boolean.valueOf(zBooleanValue3), str, str2, str3, str4, str5, str6, universalLinkData, null, null, str7, list, list2, null, num, h.a(universalContentData.getStyle(), universalContentData2.getStyle()), str8, universalTrackingData, repeat, null, null, null, 14715904, null);
    }
}
