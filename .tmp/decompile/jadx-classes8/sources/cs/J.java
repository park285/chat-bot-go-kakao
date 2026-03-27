package cs;

import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WarehouseInfoEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b*\b\u0007\u0018\u00002\u00020\u0001B×\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b*\u0010)R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b-\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\"\u0010/R\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010.\u001a\u0004\b0\u0010/R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010)R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u0010/R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010#\u001a\u0004\b\u001e\u0010%R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010#\u001a\u0004\b9\u0010%R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b+\u0010%R\u001a\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010'\u001a\u0004\b;\u0010)R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b&\u0010=R\u001a\u0010\u0017\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010'\u001a\u0004\b5\u0010)R\u001a\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b>\u0010)R\u001a\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b7\u0010)R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010#\u001a\u0004\b8\u0010%R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b:\u0010)¨\u0006?"}, d2 = {"Lcs/J;", "", "", "id", "chatId", "", "name", "description", "profileImageUrl", "hostId", "", "accessiblePrevChat", "membersInvitable", "status", "", "revision", "isShowWelcomeNotice", "accessibleLogId", "userDeleteAllId", "createAt", "warehouseBackupStatus", "Ldw/e;", "aiChatBotManagementRole", "permission", "staff", "pinCode", "pinCodeExpiredAt", "restrictions", "<init>", "(Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;IZJJJLjava/lang/String;Ldw/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "a", "Ljava/lang/Long;", "h", "()Ljava/lang/Long;", "b", "J", "d", "()J", "c", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "f", "e", "n", "g", "Z", "()Z", "i", "r", "I", "p", "()I", "k", "u", "l", "m", "s", "o", "t", "Ldw/e;", "()Ldw/e;", "q", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String hostId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean accessiblePrevChat;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean membersInvitable;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String status;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int revision;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final boolean isShowWelcomeNotice;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final long accessibleLogId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final long userDeleteAllId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final long createAt;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String warehouseBackupStatus;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final dw.e aiChatBotManagementRole;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String permission;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String staff;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final String pinCode;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final long pinCodeExpiredAt;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final String restrictions;

    public J(Long l, long j, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, int i, boolean z3, long j2, long j3, long j4, String str6, dw.e eVar, String str7, String str8, String str9, long j5, String str10) {
        Intrinsics.j(str, "name");
        Intrinsics.j(str4, "hostId");
        Intrinsics.j(str5, "status");
        Intrinsics.j(str6, "warehouseBackupStatus");
        Intrinsics.j(eVar, "aiChatBotManagementRole");
        Intrinsics.j(str7, "permission");
        Intrinsics.j(str8, "staff");
        Intrinsics.j(str9, "pinCode");
        this.id = l;
        this.chatId = j;
        this.name = str;
        this.description = str2;
        this.profileImageUrl = str3;
        this.hostId = str4;
        this.accessiblePrevChat = z;
        this.membersInvitable = z2;
        this.status = str5;
        this.revision = i;
        this.isShowWelcomeNotice = z3;
        this.accessibleLogId = j2;
        this.userDeleteAllId = j3;
        this.createAt = j4;
        this.warehouseBackupStatus = str6;
        this.aiChatBotManagementRole = eVar;
        this.permission = str7;
        this.staff = str8;
        this.pinCode = str9;
        this.pinCodeExpiredAt = j5;
        this.restrictions = str10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAccessibleLogId() {
        return this.accessibleLogId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAccessiblePrevChat() {
        return this.accessiblePrevChat;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final dw.e getAiChatBotManagementRole() {
        return this.aiChatBotManagementRole;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCreateAt() {
        return this.createAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHostId() {
        return this.hostId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getMembersInvitable() {
        return this.membersInvitable;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPermission() {
        return this.permission;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPinCode() {
        return this.pinCode;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final long getPinCodeExpiredAt() {
        return this.pinCodeExpiredAt;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getRestrictions() {
        return this.restrictions;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getStaff() {
        return this.staff;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getUserDeleteAllId() {
        return this.userDeleteAllId;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getWarehouseBackupStatus() {
        return this.warehouseBackupStatus;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsShowWelcomeNotice() {
        return this.isShowWelcomeNotice;
    }

    public /* synthetic */ J(Long l, long j, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, int i, boolean z3, long j2, long j3, long j4, String str6, dw.e eVar, String str7, String str8, String str9, long j5, String str10, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, j, str, str2, (i2 & 16) != 0 ? "" : str3, str4, (i2 & 64) != 0 ? true : z, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z2, (i2 & 256) != 0 ? "ACTIVE" : str5, (i2 & 512) != 0 ? -1 : i, (i2 & 1024) != 0 ? true : z3, (i2 & 2048) != 0 ? 0L : j2, (i2 & 4096) != 0 ? 0L : j3, (i2 & 8192) != 0 ? 0L : j4, (i2 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? "ON" : str6, (32768 & i2) != 0 ? dw.e.HOST : eVar, (65536 & i2) != 0 ? "" : str7, (131072 & i2) != 0 ? "" : str8, (262144 & i2) != 0 ? "" : str9, (524288 & i2) != 0 ? 0L : j5, (i2 & 1048576) != 0 ? null : str10);
    }
}
