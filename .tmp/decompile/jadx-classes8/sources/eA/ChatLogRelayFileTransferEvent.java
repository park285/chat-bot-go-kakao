package eA;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eA.k, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLogRelayFileTransferEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\t\b\u0017\u0018\u0000 +2\u00020\u0001:\u0002\u0016\u0019B3\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bB;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\rB;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0010BC\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0011B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b(\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\"\u0010)\u001a\u0004\b\u001f\u0010*R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0019\u0010\u001c¨\u0006,"}, d2 = {"LeA/k;", "LUp/a;", "", "type", "", "chatRoomId", "", "relayToken", "downloadedSize", "totalSize", "<init>", "(IJLjava/lang/String;JJ)V", "chatLogId", "(IJJLjava/lang/String;JJ)V", "LeA/k$b;", "downloadType", "(ILeA/k$b;JLjava/lang/String;JJ)V", "(ILeA/k$b;JJLjava/lang/String;JJ)V", "sendingLogId", "(IJJJJ)V", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "J", "c", "()J", "Ljava/lang/String;", "e", "d", "i", "transferredSize", "h", "", "f", "Z", "()Z", "sending", "g", "LeA/k$b;", "()LeA/k$b;", "j", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ChatLogRelayFileTransferEvent extends Up.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatRoomId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String relayToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long transferredSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long totalSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean sending;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final long sendingLogId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final b downloadType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long chatLogId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: eA.k$b */
    /* JADX INFO: compiled from: ChatLogRelayFileTransferEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LeA/k$b;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "MINI", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b NORMAL = new b("NORMAL", 0);
        public static final b MINI = new b("MINI", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{NORMAL, MINI};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public ChatLogRelayFileTransferEvent(int i, long j, String str, long j2, long j3) {
        this.type = i;
        this.chatRoomId = j;
        this.relayToken = str;
        this.transferredSize = j2;
        this.sending = false;
        this.totalSize = j3;
        this.sendingLogId = 0L;
        this.downloadType = b.NORMAL;
        this.chatLogId = 0L;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatRoomId() {
        return this.chatRoomId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final b getDownloadType() {
        return this.downloadType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRelayToken() {
        return this.relayToken;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getSending() {
        return this.sending;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getSendingLogId() {
        return this.sendingLogId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTotalSize() {
        return this.totalSize;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getTransferredSize() {
        return this.transferredSize;
    }

    public String toString() {
        return "ChatLogRelayFileTransferEvent(type=" + this.type + ", chatRoomId=" + this.chatRoomId + ", relayToken='" + this.relayToken + "', transferredSize=" + this.transferredSize + ", totalSize=" + this.totalSize + ", sending=" + this.sending + ", sendingLogId=" + this.sendingLogId + ", downloadType=" + this.downloadType + ", chatLogId=" + this.chatLogId + ")";
    }

    public ChatLogRelayFileTransferEvent(int i, long j, long j2, String str, long j3, long j4) {
        this.type = i;
        this.chatRoomId = j;
        this.relayToken = str;
        this.transferredSize = j3;
        this.sending = false;
        this.totalSize = j4;
        this.sendingLogId = 0L;
        this.downloadType = b.NORMAL;
        this.chatLogId = j2;
    }

    public ChatLogRelayFileTransferEvent(int i, b bVar, long j, String str, long j2, long j3) {
        Intrinsics.j(bVar, "downloadType");
        this.type = i;
        this.chatRoomId = j;
        this.relayToken = str;
        this.transferredSize = j2;
        this.sending = false;
        this.totalSize = j3;
        this.sendingLogId = 0L;
        this.downloadType = bVar;
        this.chatLogId = 0L;
    }

    public ChatLogRelayFileTransferEvent(int i, b bVar, long j, long j2, String str, long j3, long j4) {
        Intrinsics.j(bVar, "downloadType");
        this.type = i;
        this.chatRoomId = j;
        this.relayToken = str;
        this.transferredSize = j3;
        this.sending = false;
        this.totalSize = j4;
        this.sendingLogId = 0L;
        this.downloadType = bVar;
        this.chatLogId = j2;
    }

    public ChatLogRelayFileTransferEvent(int i, long j, long j2, long j3, long j4) {
        this.type = i;
        this.chatRoomId = j;
        this.sendingLogId = j2;
        this.transferredSize = j3;
        this.sending = true;
        this.totalSize = j4;
        this.relayToken = null;
        this.downloadType = b.NORMAL;
        this.chatLogId = 0L;
    }
}
