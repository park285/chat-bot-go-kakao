package cs;

import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecommendedUserEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b0\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001 Bõ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u00101\u001a\u0004\b2\u00103R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010(\u001a\u0004\b5\u0010*R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b6\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b7\u0010*R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b8\u00103R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b/\u0010*R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b9\u0010'R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010%\u001a\u0004\b+\u0010'R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b \u0010*R\u001a\u0010\u0017\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010:\u001a\u0004\b4\u0010<R\u001a\u0010\u0019\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010>\u001a\u0004\b=\u0010@R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010A\u001a\u0004\b-\u0010B¨\u0006C"}, d2 = {"Lcs/F;", "", "", "primaryKey", "userId", "", "nickName", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "", "type", "phoneNumber", "statusMessage", "uuid", "accountId", "userType", "ext", "screenToken", "", "suspended", "directChatId", "accessPermit", "verifiedCreator", "hidden", "suspectedImpostor", "encryptType", "<init>", "(Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILjava/lang/String;JLjava/lang/Boolean;JLjava/lang/String;ZLjava/lang/Boolean;ZLjava/lang/Integer;)V", "encryptedString", "c", "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/Long;", "l", "()Ljava/lang/Long;", "b", "J", "s", "()J", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "d", "m", "e", "g", "f", "j", "I", "r", "()I", "h", "k", "o", "u", "t", "n", "Ljava/lang/Boolean;", "q", "()Ljava/lang/Boolean;", "p", "Z", "v", "()Z", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long primaryKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String nickName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String phoneNumber;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String statusMessage;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String uuid;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Long accountId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int userType;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final String ext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final long screenToken;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Boolean suspended;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final long directChatId;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String accessPermit;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final boolean verifiedCreator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Boolean hidden;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final boolean suspectedImpostor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Integer encryptType;

    public F() {
        this(null, 0L, null, null, null, null, 0, null, null, null, null, 0, null, 0L, null, 0L, null, false, null, false, null, 2097151, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getAccountId() {
        return this.accountId;
    }

    public final String c(String encryptedString) {
        Object objB;
        String str;
        Integer num = this.encryptType;
        if (num == null) {
            return encryptedString;
        }
        int iIntValue = num.intValue();
        if (this.encryptType.intValue() > 0) {
            try {
                Result.Companion companion = Result.D;
                objB = Result.b(com.kakao.talk.util.f.b.a(iIntValue).a(encryptedString));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            Result.e(objB);
            if (Result.g(objB)) {
                objB = encryptedString;
            }
            str = (String) objB;
        } else {
            str = encryptedString;
        }
        return str == null ? encryptedString : str;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getDirectChatId() {
        return this.directChatId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getEncryptType() {
        return this.encryptType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getExt() {
        return this.ext;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Long getPrimaryKey() {
        return this.primaryKey;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getScreenToken() {
        return this.screenToken;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getSuspectedImpostor() {
        return this.suspectedImpostor;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Boolean getSuspended() {
        return this.suspended;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final int getUserType() {
        return this.userType;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getVerifiedCreator() {
        return this.verifiedCreator;
    }

    public F(Long l, long j, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Long l2, int i2, String str8, long j2, Boolean bool, long j3, String str9, boolean z, Boolean bool2, boolean z2, Integer num) {
        this.primaryKey = l;
        this.userId = j;
        this.nickName = str;
        this.profileImageUrl = str2;
        this.fullProfileImageUrl = str3;
        this.originalProfileImageUrl = str4;
        this.type = i;
        this.phoneNumber = str5;
        this.statusMessage = str6;
        this.uuid = str7;
        this.accountId = l2;
        this.userType = i2;
        this.ext = str8;
        this.screenToken = j2;
        this.suspended = bool;
        this.directChatId = j3;
        this.accessPermit = str9;
        this.verifiedCreator = z;
        this.hidden = bool2;
        this.suspectedImpostor = z2;
        this.encryptType = num;
    }

    public /* synthetic */ F(Long l, long j, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Long l2, int i2, String str8, long j2, Boolean bool, long j3, String str9, boolean z, Boolean bool2, boolean z2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : l, (i3 & 2) != 0 ? 0L : j, (i3 & 4) != 0 ? null : str, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? Qr.w.UNDEFINED.getValue() : i, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str5, (i3 & 256) != 0 ? null : str6, (i3 & 512) != 0 ? null : str7, (i3 & 1024) != 0 ? null : l2, (i3 & 2048) != 0 ? Lp.d.UNDEFINED.getValue() : i2, (i3 & 4096) != 0 ? null : str8, (i3 & 8192) != 0 ? 0L : j2, (i3 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : bool, (i3 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? 0L : j3, (i3 & 65536) != 0 ? null : str9, (i3 & 131072) != 0 ? false : z, (i3 & 262144) != 0 ? null : bool2, (i3 & 524288) != 0 ? false : z2, (i3 & 1048576) != 0 ? 0 : num);
    }
}
