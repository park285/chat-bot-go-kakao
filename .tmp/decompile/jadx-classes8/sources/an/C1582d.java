package an;

import com.kakao.talk.bubble.log.LogItem;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.TalkShareService;
import iq.EnumC2825b;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1147l;
import ry0.C2730t;

/* JADX INFO: renamed from: an.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014Ja\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0017\u001a\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJc\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lan/d;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "chatLogId", "", "chatMessageType", "", "isSender", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "info", "Ljava/lang/Runnable;", "success", "", "pollType", "", "h", "(Lhp/t;JIZLcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Ljava/lang/Runnable;Ljava/lang/String;)V", "clickUrl", "clickPosition", "cardPosition", "e", "(Lhp/t;JIZLcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "d", "(Lhp/t;JILcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;I)V", "g", "(Lhp/t;JILcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Ljava/lang/String;Ljava/lang/Runnable;)V", "isPlusFriendChatAndMoa", "Lcom/kakao/talk/bubble/log/LogItem;", "b", "(JLcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;IZLjava/lang/String;Ljava/lang/String;IZLjava/lang/String;)Lcom/kakao/talk/bubble/log/LogItem;", "a", "(Lhp/t;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1582d {
    public static final C1582d a = new C1582d();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: an.d$a */
    /* JADX INFO: compiled from: PlusLeverageLog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0006J\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lan/d$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "()Ljava/lang/String;", "", "index", "(I)Ljava/lang/String;", "Ljava/lang/String;", "ThumbnailListItem", "Thumbnail", "Profile", "Header", "TextItem", "Social", "ListItem", "ButtonListItem", "ServiceName", "SST", "CarouselHead", "CarouselTail", "Public", "Forward", "ThumbnailTitle", "ImageTitle", "QuickReply", "AdultVerify", "AdultConfirm", "Video", "AfterButtonListItem", "OptionListItem", "CatalogListItem", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        private final String value;
        public static final a ThumbnailListItem = new a("ThumbnailListItem", 0, "THL");
        public static final a Thumbnail = new a("Thumbnail", 1, "TH");
        public static final a Profile = new a("Profile", 2, "PR");
        public static final a Header = new a("Header", 3, "HD");
        public static final a TextItem = new a("TextItem", 4, "TI");
        public static final a Social = new a("Social", 5, "SO");
        public static final a ListItem = new a("ListItem", 6, "ITL");
        public static final a ButtonListItem = new a("ButtonListItem", 7, "BUL");
        public static final a ServiceName = new a("ServiceName", 8, "SNM");
        public static final a SST = new a("SST", 9, "SST");
        public static final a CarouselHead = new a("CarouselHead", 10, "CHD");
        public static final a CarouselTail = new a("CarouselTail", 11, "CTA");
        public static final a Public = new a("Public", 12, "P");
        public static final a Forward = new a("Forward", 13, "FW");
        public static final a ThumbnailTitle = new a("ThumbnailTitle", 14, "THT");
        public static final a ImageTitle = new a("ImageTitle", 15, "IMT");
        public static final a QuickReply = new a("QuickReply", 16, "QR");
        public static final a AdultVerify = new a("AdultVerify", 17, "VER");
        public static final a AdultConfirm = new a("AdultConfirm", 18, "CON");
        public static final a Video = new a("Video", 19, "V");
        public static final a AfterButtonListItem = new a("AfterButtonListItem", 20, "AFTERBUL");
        public static final a OptionListItem = new a("OptionListItem", 21, "OPT");
        public static final a CatalogListItem = new a("CatalogListItem", 22, "CTL");

        private static final /* synthetic */ a[] $values() {
            return new a[]{ThumbnailListItem, Thumbnail, Profile, Header, TextItem, Social, ListItem, ButtonListItem, ServiceName, SST, CarouselHead, CarouselTail, Public, Forward, ThumbnailTitle, ImageTitle, QuickReply, AdultVerify, AdultConfirm, Video, AfterButtonListItem, OptionListItem, CatalogListItem};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: value, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public final String value(int index) {
            return this.value + index;
        }
    }

    public static /* synthetic */ LogItem c(C1582d c1582d, long j, PlusLeverageInfo plusLeverageInfo, int i, boolean z, String str, String str2, int i2, boolean z2, String str3, int i3, Object obj) {
        return c1582d.b((i3 & 1) != 0 ? 0L : j, plusLeverageInfo, i, z, str, str2, i2, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z2, (i3 & 256) != 0 ? null : str3);
    }

    public final boolean a(C2730t chatRoom) {
        return chatRoom != null && C2844b.s(chatRoom.y1()) && lM.a.a.l();
    }

    public final LogItem b(long chatLogId, PlusLeverageInfo info, int chatMessageType, boolean isSender, String clickUrl, String clickPosition, int cardPosition, boolean isPlusFriendChatAndMoa, String pollType) {
        LogItem logItem = new LogItem(info.getServiceId(), isSender, chatMessageType, (String) null, info.getDocId(), (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, 0L, (String) null, (String) null, (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4194280, (DefaultConstructorMarker) null);
        logItem.j(!StringsKt__StringsKt.z0(info.getCarouselType()) ? info.getCarouselType() : !StringsKt__StringsKt.z0(info.getInteractiveType()) ? info.getInteractiveType() : info.getSubType());
        String subDocId = info.getSubDocId();
        if (subDocId != null && !StringsKt__StringsKt.z0(subDocId)) {
            logItem.h(info.getSubDocId());
        }
        String tagDocId = info.getTagDocId();
        if (tagDocId != null && !StringsKt__StringsKt.z0(tagDocId)) {
            logItem.i(info.getTagDocId());
        }
        if (info.getVendor() != null) {
            logItem.l(info.getVendor());
        }
        if (isPlusFriendChatAndMoa) {
            logItem.g("plusfriend_moa");
        } else {
            String referrer = info.getReferrer();
            if (referrer != null && !StringsKt__StringsKt.z0(referrer)) {
                logItem.g(info.getReferrer());
            }
        }
        if (clickUrl != null && !StringsKt__StringsKt.z0(clickUrl)) {
            logItem.d(clickUrl);
        }
        if (clickPosition != null && !StringsKt__StringsKt.z0(clickPosition)) {
            logItem.c(clickPosition);
        }
        if (cardPosition > 0) {
            logItem.a(cardPosition);
        }
        if (pollType != null && !StringsKt__StringsKt.z0(pollType)) {
            logItem.f(pollType);
        }
        logItem.b(String.valueOf(chatLogId));
        logItem.k(System.currentTimeMillis());
        logItem.e(C1583e.b(5));
        return logItem;
    }

    public final void d(C2730t chatRoom, long chatLogId, int chatMessageType, PlusLeverageInfo info, int cardPosition) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (C1147l.c(Kp.b.a).b().t() && info != null) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("cview", chatRoom, kotlin.collections.i.listOf(c(this, chatLogId, info, chatMessageType, false, null, null, cardPosition, a(chatRoom), null, 256, null)))).j0(FP.b.Companion.a());
        }
    }

    public final void e(C2730t chatRoom, long chatLogId, int chatMessageType, boolean isSender, PlusLeverageInfo info, String clickUrl, String clickPosition, int cardPosition, String pollType) {
        Intrinsics.j(chatRoom, "chatRoom");
        if (C1147l.c(Kp.b.a).b().t() && info != null) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("click", chatRoom, kotlin.collections.i.listOf(b(chatLogId, info, chatMessageType, isSender, clickUrl, clickPosition, cardPosition, a(chatRoom), pollType)))).j0(FP.b.Companion.a());
        }
    }

    public final void g(C2730t chatRoom, long chatLogId, int chatMessageType, PlusLeverageInfo info, String pollType, Runnable success) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(pollType, "pollType");
        Intrinsics.j(success, "success");
        if (C1147l.c(Kp.b.a).b().t() && info != null) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("fview", chatRoom, kotlin.collections.i.listOf(b(chatLogId, info, chatMessageType, false, null, null, 0, a(chatRoom), pollType)))).j0(new b(success, FP.e.f.a().c()));
        }
    }

    public final void h(C2730t chatRoom, long chatLogId, int chatMessageType, boolean isSender, PlusLeverageInfo info, Runnable success, String pollType) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(success, "success");
        if (C1147l.c(Kp.b.a).b().t() && info != null) {
            ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("vimp", chatRoom, kotlin.collections.i.listOf(b(chatLogId, info, chatMessageType, isSender, null, null, 0, a(chatRoom), pollType)))).j0(new c(success, FP.e.f.a().c()));
        }
    }

    /* JADX INFO: renamed from: an.d$b */
    /* JADX INFO: compiled from: PlusLeverageLog.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"an/d$b", "LFP/b;", "Ljava/lang/Void;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "t", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Ljava/lang/Void;)V", "Lretrofit2/d;", "call", "", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends FP.b<Void> {
        public final /* synthetic */ Runnable C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, FP.e eVar) {
            super(eVar);
            this.C = runnable;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, Void t) throws Throwable {
            Intrinsics.j(status, "status");
            this.C.run();
        }

        public void onFailure(retrofit2.d<Void> call, Throwable t) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t, "t");
        }

        public void onFailed() {
        }
    }

    /* JADX INFO: renamed from: an.d$c */
    /* JADX INFO: compiled from: PlusLeverageLog.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"an/d$c", "LFP/b;", "Ljava/lang/Void;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "aVoid", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Ljava/lang/Void;)V", "Lretrofit2/d;", "call", "", "t", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends FP.b<Void> {
        public final /* synthetic */ Runnable C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Runnable runnable, FP.e eVar) {
            super(eVar);
            this.C = runnable;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, Void aVoid) throws Throwable {
            Intrinsics.j(status, "status");
            this.C.run();
        }

        public void onFailure(retrofit2.d<Void> call, Throwable t) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t, "t");
        }

        public void onFailed() {
        }
    }
}
