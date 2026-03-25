package an;

import com.kakao.talk.bubble.alimtalk.model.AlimtalkInfo;
import com.kakao.talk.bubble.log.LogItem;
import com.kakao.talk.net.okhttp.model.Status;
import com.kakao.talk.net.retrofit.service.TalkShareService;
import jp.C2844b;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: renamed from: an.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlimtalkLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lan/a;", "", "<init>", "()V", "Lhp/t;", "chatRoom", "", "chatLogId", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "info", "Ljava/lang/Runnable;", "success", "", "d", "(Lhp/t;JLcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;Ljava/lang/Runnable;)V", "", "clickUrl", "clickPos", "c", "(Lhp/t;JLcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;Ljava/lang/String;Ljava/lang/String;)V", "", "isPlusFriendChatAndMoa", "Lcom/kakao/talk/bubble/log/LogItem;", "b", "(JLcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;Ljava/lang/String;Ljava/lang/String;Z)Lcom/kakao/talk/bubble/log/LogItem;", "a", "(Lhp/t;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1579a {
    public static final C1579a a = new C1579a();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: an.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AlimtalkLog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\b\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lan/a$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "", "index", "getValue", "(I)Ljava/lang/String;", "Ljava/lang/String;", "()Ljava/lang/String;", "ThumbnailListItem", "ButtonList", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnumC0202a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC0202a[] $VALUES;
        private final String value;
        public static final EnumC0202a ThumbnailListItem = new EnumC0202a("ThumbnailListItem", 0, "THL");
        public static final EnumC0202a ButtonList = new EnumC0202a("ButtonList", 1, "BUL");

        private static final /* synthetic */ EnumC0202a[] $values() {
            return new EnumC0202a[]{ThumbnailListItem, ButtonList};
        }

        static {
            EnumC0202a[] enumC0202aArr$values = $values();
            $VALUES = enumC0202aArr$values;
            $ENTRIES = EnumEntriesKt.a(enumC0202aArr$values);
        }

        private EnumC0202a(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<EnumC0202a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0202a valueOf(String str) {
            return (EnumC0202a) Enum.valueOf(EnumC0202a.class, str);
        }

        public static EnumC0202a[] values() {
            return (EnumC0202a[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }

        public final String getValue(int index) {
            return this.value + index;
        }
    }

    public final boolean a(C2730t chatRoom) {
        return C2844b.s(chatRoom.y1()) && lM.a.a.l();
    }

    public final LogItem b(long chatLogId, AlimtalkInfo info, String clickUrl, String clickPos, boolean isPlusFriendChatAndMoa) {
        LogItem logItem = new LogItem(info.getServiceId(), false, Op.c.Alimtalk.getValue(), info.getType(), info.getDocId(), info.getSubDocId(), info.getTagDocId(), clickUrl, (String) null, clickPos, 0, (String) null, (String) null, System.currentTimeMillis(), String.valueOf(chatLogId), C1581c.a.a(5), (String) null, 0L, 0L, (String) null, (String) null, (String) null, 4136194, (DefaultConstructorMarker) null);
        if (isPlusFriendChatAndMoa) {
            logItem.g("plusfriend_moa");
        }
        if (info.getVendor() != null) {
            logItem.l(info.getVendor());
        }
        return logItem;
    }

    public final void c(C2730t chatRoom, long chatLogId, AlimtalkInfo info, String clickUrl, String clickPos) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(clickUrl, "clickUrl");
        Intrinsics.j(clickPos, "clickPos");
        if (info == null) {
            return;
        }
        ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("click", chatRoom, kotlin.collections.i.listOf(b(chatLogId, info, clickUrl, clickPos, a(chatRoom))))).j0(FP.b.Companion.a());
    }

    public final void d(C2730t chatRoom, long chatLogId, AlimtalkInfo info, Runnable success) {
        Intrinsics.j(chatRoom, "chatRoom");
        Intrinsics.j(success, "success");
        if (info == null) {
            return;
        }
        ((TalkShareService) EP.a.a(TalkShareService.class)).a(com.kakao.talk.net.retrofit.service.scrap.a.C.a("vimp", chatRoom, kotlin.collections.i.listOf(b(chatLogId, info, null, null, a(chatRoom))))).j0(new b(success, FP.e.f.a().c()));
    }

    /* JADX INFO: renamed from: an.a$b */
    /* JADX INFO: compiled from: AlimtalkLog.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"an/a$b", "LFP/b;", "Ljava/lang/Void;", "Lcom/kakao/talk/net/okhttp/model/Status;", "status", "aVoid", "", "c", "(Lcom/kakao/talk/net/okhttp/model/Status;Ljava/lang/Void;)V", "onFailed", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends FP.b<Void> {
        public final /* synthetic */ Runnable C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, FP.e eVar) {
            super(eVar);
            this.C = runnable;
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSucceed(Status status, Void aVoid) throws Throwable {
            Intrinsics.j(status, "status");
            this.C.run();
        }

        public void onFailed() {
        }
    }
}
