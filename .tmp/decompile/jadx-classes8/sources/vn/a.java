package vn;

import com.kakao.talk.bubble.universal.data.dto.UniversalContentDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalStyleDataDto;
import com.kakao.talk.bubble.universal.data.model.UniversalButtonData;
import com.kakao.talk.bubble.universal.data.model.UniversalChipData;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.bubble.universal.data.model.UniversalTextListData;
import com.kakao.talk.bubble.universal.data.model.UniversalTrackingData;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wn.UniversalContentData;

/* JADX INFO: compiled from: UniversalContentDataMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "Lwn/b;", "b", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;)Lwn/b;", "", "value", "", "a", "(Ljava/lang/String;)I", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final int a(String str) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return !Intrinsics.e(lowerCase, "horizontal") ? 1 : 0;
    }

    public static final UniversalContentData b(UniversalContentDataDto universalContentDataDto) {
        Intrinsics.j(universalContentDataDto, "<this>");
        Boolean markdown = universalContentDataDto.getMarkdown();
        Boolean linkify = universalContentDataDto.getLinkify();
        Boolean search = universalContentDataDto.getSearch();
        String txt = universalContentDataDto.getTxt();
        String txtid = universalContentDataDto.getTxtid();
        String src = universalContentDataDto.getSrc();
        String darksrc = universalContentDataDto.getDarksrc();
        String srcid = universalContentDataDto.getSrcid();
        String usrid = universalContentDataDto.getUsrid();
        Float w = universalContentDataDto.getW();
        Float h = universalContentDataDto.getH();
        UniversalLinkData link = universalContentDataDto.getLink();
        String alt = universalContentDataDto.getAlt();
        int iA = a(universalContentDataDto.getDir());
        List<UniversalTextListData> listH = universalContentDataDto.h();
        List<UniversalButtonData> listB = universalContentDataDto.b();
        List<UniversalChipData> listC = universalContentDataDto.c();
        String thumb = universalContentDataDto.getThumb();
        UniversalTrackingData tracking = universalContentDataDto.getTracking();
        Float repeat = universalContentDataDto.getRepeat();
        String t = universalContentDataDto.getT();
        String d = universalContentDataDto.getD();
        Boolean rich = universalContentDataDto.getRich();
        UniversalStyleDataDto style = universalContentDataDto.getStyle();
        return new UniversalContentData(markdown, linkify, search, txt, txtid, src, darksrc, srcid, usrid, link, w, h, alt, listH, listB, listC, Integer.valueOf(iA), style != null ? d.c(style) : null, thumb, tracking, repeat, t, d, rich);
    }
}
