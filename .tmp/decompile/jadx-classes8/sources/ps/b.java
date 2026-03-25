package ps;

import kotlin.Metadata;

/* JADX INFO: compiled from: OpenProfileEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010!R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u0013\u0010!R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b\u001f\u0010!R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b$\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b\"\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b(\u0010!¨\u0006)"}, d2 = {"Lps/b;", "", "", "linkId", "userId", "", "profileType", "linkMemberType", "", "nickname", "profileImageUrl", "fProfileImageUrl", "oProfileImageUrl", "token", "profileLinkId", "privilege", "v", "<init>", "(Ljava/lang/Long;JIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "J", "k", "()J", "c", "I", "i", "()I", "d", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "g", "h", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "l", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long linkId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int profileType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int linkMemberType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String nickname;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String profileImageUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String fProfileImageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String oProfileImageUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Integer token;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Integer profileLinkId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Integer privilege;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String v;

    public b(Long l, long j, int i, int i2, String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, String str5) {
        this.linkId = l;
        this.userId = j;
        this.profileType = i;
        this.linkMemberType = i2;
        this.nickname = str;
        this.profileImageUrl = str2;
        this.fProfileImageUrl = str3;
        this.oProfileImageUrl = str4;
        this.token = num;
        this.profileLinkId = num2;
        this.privilege = num3;
        this.v = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFProfileImageUrl() {
        return this.fProfileImageUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getLinkId() {
        return this.linkId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLinkMemberType() {
        return this.linkMemberType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOProfileImageUrl() {
        return this.oProfileImageUrl;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getPrivilege() {
        return this.privilege;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getProfileLinkId() {
        return this.profileLinkId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getProfileType() {
        return this.profileType;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getV() {
        return this.v;
    }
}
