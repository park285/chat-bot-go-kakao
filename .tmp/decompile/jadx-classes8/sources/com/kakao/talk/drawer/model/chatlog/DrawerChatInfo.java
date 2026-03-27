package com.kakao.talk.drawer.model.chatlog;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Qy0.i;
import com.kakao.talk.drawer.model.chatlog.DrawerBackupChatLog;
import com.kakao.talk.drawer.model.chatlog.DrawerChatInfoMember;
import com.kakao.talk.drawer.model.chatlog.DrawerChatMeta;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: DrawerChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b7\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0002-YB§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019B¡\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0018\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u00102\u001a\u0004\b/\u00100R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00103\u0012\u0004\b5\u00102\u001a\u0004\b4\u0010'R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u00102\u001a\u0004\b8\u0010)R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u00107\u0012\u0004\b<\u00102\u001a\u0004\b;\u0010)R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010.\u0012\u0004\b?\u00102\u001a\u0004\b>\u00100R \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010.\u0012\u0004\bB\u00102\u001a\u0004\bA\u00100R*\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u00102\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010J\u0012\u0004\bL\u00102\u001a\u0004\b6\u0010KR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010J\u0012\u0004\bN\u00102\u001a\u0004\b:\u0010KR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010O\u0012\u0004\bR\u00102\u001a\u0004\bP\u0010QR \u0010\u0014\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00107\u0012\u0004\bS\u00102\u001a\u0004\bC\u0010)R \u0010\u0015\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010T\u0012\u0004\bV\u00102\u001a\u0004\bM\u0010UR \u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u0010T\u0012\u0004\bW\u00102\u001a\u0004\b=\u0010UR \u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010.\u0012\u0004\bX\u00102\u001a\u0004\b@\u00100¨\u0006Z"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo;", "", "", "chatId", "", "type", "", "memberCnt", "newMsgCnt", "lastLogId", "lastSeenLogId", "Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "lastChatLog", "", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatMeta;", "chatMetas", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "displayMembers", "", "pushAlert", "joinedAtForNewMem", "left", "invalidNewMessageCount", "inviterId", "<init>", "(JLjava/lang/String;IIJJLcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;IZZJ)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;IIJJLcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;IZZJLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "n", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "getChatId$annotations", "()V", "Ljava/lang/String;", "m", "getType$annotations", "c", "I", "j", "getMemberCnt$annotations", "d", "k", "getNewMsgCnt$annotations", "e", "getLastLogId", "getLastLogId$annotations", "f", "h", "getLastSeenLogId$annotations", "g", "Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "getLastChatLog", "()Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "setLastChatLog", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;)V", "getLastChatLog$annotations", "Ljava/util/List;", "()Ljava/util/List;", "getChatMetas$annotations", "i", "getDisplayMembers$annotations", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "getPushAlert$annotations", "getJoinedAtForNewMem$annotations", "Z", "()Z", "getLeft$annotations", "getInvalidNewMessageCount$annotations", "getInviterId$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerChatInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    @JvmField
    public static final KSerializer<Object>[] p = {null, null, null, null, null, null, null, new f<>(DrawerChatMeta.a.a), new f<>(DrawerChatInfoMember.a.a), null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int memberCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int newMsgCnt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long lastLogId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long lastSeenLogId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public DrawerBackupChatLog lastChatLog;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<DrawerChatMeta> chatMetas;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<DrawerChatInfoMember> displayMembers;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean pushAlert;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final int joinedAtForNewMem;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean left;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean invalidNewMessageCount;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final long inviterId;

    /* JADX INFO: compiled from: DrawerChatInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerChatInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DrawerChatInfo() {
        this(0L, (String) null, 0, 0, 0L, 0L, (DrawerBackupChatLog) null, (List) null, (List) null, (Boolean) null, 0, false, false, 0L, 16383, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void n(DrawerChatInfo self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = p;
        if (output.o(serialDesc, 0) || self.chatId != 0) {
            output.s(serialDesc, 0, self.chatId);
        }
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.type, "")) {
            output.n(serialDesc, 1, self.type);
        }
        if (output.o(serialDesc, 2) || self.memberCnt != 0) {
            output.l(serialDesc, 2, self.memberCnt);
        }
        if (output.o(serialDesc, 3) || self.newMsgCnt != 0) {
            output.l(serialDesc, 3, self.newMsgCnt);
        }
        if (output.o(serialDesc, 4) || self.lastLogId != 0) {
            output.s(serialDesc, 4, self.lastLogId);
        }
        if (output.o(serialDesc, 5) || self.lastSeenLogId != 0) {
            output.s(serialDesc, 5, self.lastSeenLogId);
        }
        if (output.o(serialDesc, 6) || self.lastChatLog != null) {
            output.z(serialDesc, 6, DrawerBackupChatLog.a.a, self.lastChatLog);
        }
        if (output.o(serialDesc, 7) || self.chatMetas != null) {
            output.z(serialDesc, 7, pVarArr[7], self.chatMetas);
        }
        if (output.o(serialDesc, 8) || self.displayMembers != null) {
            output.z(serialDesc, 8, pVarArr[8], self.displayMembers);
        }
        if (output.o(serialDesc, 9) || self.pushAlert != null) {
            output.z(serialDesc, 9, i.a, self.pushAlert);
        }
        if (output.o(serialDesc, 10) || self.joinedAtForNewMem != 0) {
            output.l(serialDesc, 10, self.joinedAtForNewMem);
        }
        if (output.o(serialDesc, 11) || self.left) {
            output.m(serialDesc, 11, self.left);
        }
        if (output.o(serialDesc, 12) || self.invalidNewMessageCount) {
            output.m(serialDesc, 12, self.invalidNewMessageCount);
        }
        if (!output.o(serialDesc, 13) && self.inviterId == 0) {
            return;
        }
        output.s(serialDesc, 13, self.inviterId);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    public final List<DrawerChatMeta> c() {
        return this.chatMetas;
    }

    public final List<DrawerChatInfoMember> d() {
        return this.displayMembers;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getInvalidNewMessageCount() {
        return this.invalidNewMessageCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerChatInfo)) {
            return false;
        }
        DrawerChatInfo drawerChatInfo = (DrawerChatInfo) other;
        return this.chatId == drawerChatInfo.chatId && Intrinsics.e(this.type, drawerChatInfo.type) && this.memberCnt == drawerChatInfo.memberCnt && this.newMsgCnt == drawerChatInfo.newMsgCnt && this.lastLogId == drawerChatInfo.lastLogId && this.lastSeenLogId == drawerChatInfo.lastSeenLogId && Intrinsics.e(this.lastChatLog, drawerChatInfo.lastChatLog) && Intrinsics.e(this.chatMetas, drawerChatInfo.chatMetas) && Intrinsics.e(this.displayMembers, drawerChatInfo.displayMembers) && Intrinsics.e(this.pushAlert, drawerChatInfo.pushAlert) && this.joinedAtForNewMem == drawerChatInfo.joinedAtForNewMem && this.left == drawerChatInfo.left && this.invalidNewMessageCount == drawerChatInfo.invalidNewMessageCount && this.inviterId == drawerChatInfo.inviterId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getInviterId() {
        return this.inviterId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getJoinedAtForNewMem() {
        return this.joinedAtForNewMem;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getLastSeenLogId() {
        return this.lastSeenLogId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.chatId) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.memberCnt)) * 31) + Integer.hashCode(this.newMsgCnt)) * 31) + Long.hashCode(this.lastLogId)) * 31) + Long.hashCode(this.lastSeenLogId)) * 31;
        DrawerBackupChatLog drawerBackupChatLog = this.lastChatLog;
        int iHashCode2 = (iHashCode + (drawerBackupChatLog == null ? 0 : drawerBackupChatLog.hashCode())) * 31;
        List<DrawerChatMeta> list = this.chatMetas;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<DrawerChatInfoMember> list2 = this.displayMembers;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.pushAlert;
        return ((((((((iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 31) + Integer.hashCode(this.joinedAtForNewMem)) * 31) + Boolean.hashCode(this.left)) * 31) + Boolean.hashCode(this.invalidNewMessageCount)) * 31) + Long.hashCode(this.inviterId);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMemberCnt() {
        return this.memberCnt;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getNewMsgCnt() {
        return this.newMsgCnt;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Boolean getPushAlert() {
        return this.pushAlert;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public String toString() {
        return "DrawerChatInfo(chatId=" + this.chatId + ", type=" + this.type + ", memberCnt=" + this.memberCnt + ", newMsgCnt=" + this.newMsgCnt + ", lastLogId=" + this.lastLogId + ", lastSeenLogId=" + this.lastSeenLogId + ", lastChatLog=" + this.lastChatLog + ", chatMetas=" + this.chatMetas + ", displayMembers=" + this.displayMembers + ", pushAlert=" + this.pushAlert + ", joinedAtForNewMem=" + this.joinedAtForNewMem + ", left=" + this.left + ", invalidNewMessageCount=" + this.invalidNewMessageCount + ", inviterId=" + this.inviterId + ")";
    }

    public /* synthetic */ DrawerChatInfo(int i, long j, String str, int i2, int i3, long j2, long j3, DrawerBackupChatLog drawerBackupChatLog, List list, List list2, Boolean bool, int i4, boolean z, boolean z2, long j4, T0 t0) {
        if ((i & 1) == 0) {
            this.chatId = 0L;
        } else {
            this.chatId = j;
        }
        if ((i & 2) == 0) {
            this.type = "";
        } else {
            this.type = str;
        }
        if ((i & 4) == 0) {
            this.memberCnt = 0;
        } else {
            this.memberCnt = i2;
        }
        if ((i & 8) == 0) {
            this.newMsgCnt = 0;
        } else {
            this.newMsgCnt = i3;
        }
        if ((i & 16) == 0) {
            this.lastLogId = 0L;
        } else {
            this.lastLogId = j2;
        }
        if ((i & 32) == 0) {
            this.lastSeenLogId = 0L;
        } else {
            this.lastSeenLogId = j3;
        }
        if ((i & 64) == 0) {
            this.lastChatLog = null;
        } else {
            this.lastChatLog = drawerBackupChatLog;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.chatMetas = null;
        } else {
            this.chatMetas = list;
        }
        if ((i & 256) == 0) {
            this.displayMembers = null;
        } else {
            this.displayMembers = list2;
        }
        if ((i & 512) == 0) {
            this.pushAlert = null;
        } else {
            this.pushAlert = bool;
        }
        if ((i & 1024) == 0) {
            this.joinedAtForNewMem = 0;
        } else {
            this.joinedAtForNewMem = i4;
        }
        if ((i & 2048) == 0) {
            this.left = false;
        } else {
            this.left = z;
        }
        if ((i & 4096) == 0) {
            this.invalidNewMessageCount = false;
        } else {
            this.invalidNewMessageCount = z2;
        }
        if ((i & 8192) == 0) {
            this.inviterId = 0L;
        } else {
            this.inviterId = j4;
        }
    }

    public DrawerChatInfo(long j, String str, int i, int i2, long j2, long j3, DrawerBackupChatLog drawerBackupChatLog, List<DrawerChatMeta> list, List<DrawerChatInfoMember> list2, Boolean bool, int i3, boolean z, boolean z2, long j4) {
        Intrinsics.j(str, "type");
        this.chatId = j;
        this.type = str;
        this.memberCnt = i;
        this.newMsgCnt = i2;
        this.lastLogId = j2;
        this.lastSeenLogId = j3;
        this.lastChatLog = drawerBackupChatLog;
        this.chatMetas = list;
        this.displayMembers = list2;
        this.pushAlert = bool;
        this.joinedAtForNewMem = i3;
        this.left = z;
        this.invalidNewMessageCount = z2;
        this.inviterId = j4;
    }

    public /* synthetic */ DrawerChatInfo(long j, String str, int i, int i2, long j2, long j3, DrawerBackupChatLog drawerBackupChatLog, List list, List list2, Boolean bool, int i3, boolean z, boolean z2, long j4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0L : j2, (i4 & 32) != 0 ? 0L : j3, (i4 & 64) != 0 ? null : drawerBackupChatLog, (i4 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : list, (i4 & 256) != 0 ? null : list2, (i4 & 512) == 0 ? bool : null, (i4 & 1024) != 0 ? 0 : i3, (i4 & 2048) != 0 ? false : z, (i4 & 4096) != 0 ? false : z2, (i4 & 8192) != 0 ? 0L : j4);
    }
}
