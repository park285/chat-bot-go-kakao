package qA;

import iy0.r;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: KananaChatAlarm.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0007B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\tR\u0017\u0010\u000f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000e\u0010\tR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"LqA/n;", "", "", "", "remoteMessageData", "<init>", "(Ljava/util/Map;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "imageUrl", "b", "d", "title", "c", "lastMessage", "", "J", "getLastMessageTime", "()J", "lastMessageTime", "", "e", "Z", "isNew", "()Z", "f", "landingUrl", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String imageUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String lastMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long lastMessageTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isNew;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String landingUrl;

    /* JADX INFO: renamed from: qA.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KananaChatAlarm.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"LqA/n$a;", "", "<init>", "()V", "", "", "data", "", "a", "(Ljava/util/Map;)Z", "KEY_PUSH_TYPE", "Ljava/lang/String;", "PUSH_TYPE_KANANA_CHAT", "KEY_IMAGE_URL", "KEY_TITLE", "KEY_LAST_MESSAGE", "KEY_LAST_MESSAGE_TIME", "KEY_IS_NEW", "KEY_LANDING_URL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Map<String, String> data) {
            Intrinsics.j(data, "data");
            String str = data.get("pushType");
            if (str == null) {
                return false;
            }
            return Intrinsics.e(str, "persona_noti");
        }

        public Companion() {
        }
    }

    public n(Map<String, String> map) {
        Boolean boolJ1;
        Long lW;
        Intrinsics.j(map, "remoteMessageData");
        String str = map.get("imageUrl");
        this.imageUrl = str == null ? "" : str;
        String str2 = map.get("title");
        this.title = str2 == null ? "" : str2;
        String str3 = map.get("lastMessage");
        this.lastMessage = str3 == null ? "" : str3;
        String str4 = map.get("lastMessageTime");
        this.lastMessageTime = (str4 == null || (lW = r.w(str4)) == null) ? 0L : lW.longValue();
        String str5 = map.get("isNew");
        this.isNew = (str5 == null || (boolJ1 = StringsKt__StringsKt.J1(str5)) == null) ? false : boolJ1.booleanValue();
        String str6 = map.get("landingUrl");
        this.landingUrl = str6 != null ? str6 : "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLandingUrl() {
        return this.landingUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLastMessage() {
        return this.lastMessage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }
}
