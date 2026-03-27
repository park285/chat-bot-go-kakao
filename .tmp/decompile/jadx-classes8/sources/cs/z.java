package cs;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: OpenChatMemberEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b#\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u0018B\u0093\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b*\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010,\u001a\u0004\b!\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b.\u0010-R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b#\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u001a\u001a\u0004\b1\u0010\u001cR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b0\u0010\u001cR\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0014\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001d\u0010&¨\u00065"}, d2 = {"Lcs/z;", "", "", "primaryKey", "linkId", "userId", "", "type", "profileType", "memberType", "", "nickname", "profileImageUrl", "fullProfileImageUrl", "originalProfileImageUrl", "involvedChatId", "profileLinkId", "privilege", "", "isReported", "encryptType", "<init>", "(Ljava/lang/Long;JJILjava/lang/Integer;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;ZI)V", "encryptedString", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/Long;", "i", "()Ljava/lang/Long;", "b", "J", "e", "()J", "c", "o", "d", "I", "n", "()I", "Ljava/lang/Integer;", "m", "()Ljava/lang/Integer;", "f", "g", "Ljava/lang/String;", "()Ljava/lang/String;", "h", "k", "j", "l", "Z", "p", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long primaryKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long linkId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Integer profileType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int memberType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String nickname;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String fullProfileImageUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String originalProfileImageUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final long involvedChatId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Long profileLinkId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Long privilege;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final boolean isReported;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int encryptType;

    public z(Long l, long j, long j2, int i, Integer num, int i2, String str, String str2, String str3, String str4, long j3, Long l2, Long l3, boolean z, int i3) {
        this.primaryKey = l;
        this.linkId = j;
        this.userId = j2;
        this.type = i;
        this.profileType = num;
        this.memberType = i2;
        this.nickname = str;
        this.profileImageUrl = str2;
        this.fullProfileImageUrl = str3;
        this.originalProfileImageUrl = str4;
        this.involvedChatId = j3;
        this.profileLinkId = l2;
        this.privilege = l3;
        this.isReported = z;
        this.encryptType = i3;
    }

    public final String a(String encryptedString) {
        Object objB;
        int i = this.encryptType;
        if (i <= 0) {
            return encryptedString;
        }
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(com.kakao.talk.util.f.b.a(i).a(encryptedString));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
        Object obj = encryptedString;
        if (!Result.g(objB)) {
            obj = objB;
        }
        return (String) obj;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getEncryptType() {
        return this.encryptType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getInvolvedChatId() {
        return this.involvedChatId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getMemberType() {
        return this.memberType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getPrimaryKey() {
        return this.primaryKey;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getPrivilege() {
        return this.privilege;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Long getProfileLinkId() {
        return this.profileLinkId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getProfileType() {
        return this.profileType;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsReported() {
        return this.isReported;
    }
}
