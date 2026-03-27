package ps;

import Op.c;
import iq.EnumC2825b;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ps.a, reason: from toString */
/* JADX INFO: compiled from: OpenLinkEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0018\u0010\u0019Jæ\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010,\u001a\u0004\b9\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b4\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010,\u001a\u0004\b+\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b6\u0010.R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010:\u001a\u0004\b/\u0010;R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010,\u001a\u0004\b=\u0010.R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010,\u001a\u0004\b<\u0010.R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u00100\u001a\u0004\b8\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00100\u001a\u0004\b?\u0010\u001dR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010,\u001a\u0004\b>\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u00100\u001a\u0004\b2\u0010\u001d¨\u0006@"}, d2 = {"Lps/a;", "", "", "id", "userId", "", "token", "", "name", "url", "imageUrl", "type", "memberLimit", "directChatLimit", "active", "expired", "Ljava/util/Date;", "createdAt", "viewType", "pushAlert", "iconUrl", "v", "searchable", "description", "<init>", "(Ljava/lang/Long;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "a", "(Ljava/lang/Long;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Date;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lps/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "i", "()Ljava/lang/Long;", "b", "J", "r", "()J", "c", "Ljava/lang/Integer;", "o", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "l", "e", "q", "f", "j", "g", "p", "h", "k", "Ljava/util/Date;", "()Ljava/util/Date;", "m", "t", "n", "s", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenLinkEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer token;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String url;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String imageUrl;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Integer type;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer memberLimit;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Integer directChatLimit;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Integer active;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Integer expired;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Date createdAt;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Integer viewType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer pushAlert;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String iconUrl;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final String v;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Integer searchable;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final String description;

    public OpenLinkEntity(Long l, long j, Integer num, String str, String str2, String str3, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Date date, Integer num7, Integer num8, String str4, String str5, Integer num9, String str6) {
        this.id = l;
        this.userId = j;
        this.token = num;
        this.name = str;
        this.url = str2;
        this.imageUrl = str3;
        this.type = num2;
        this.memberLimit = num3;
        this.directChatLimit = num4;
        this.active = num5;
        this.expired = num6;
        this.createdAt = date;
        this.viewType = num7;
        this.pushAlert = num8;
        this.iconUrl = str4;
        this.v = str5;
        this.searchable = num9;
        this.description = str6;
    }

    public static /* synthetic */ OpenLinkEntity b(OpenLinkEntity openLinkEntity, Long l, long j, Integer num, String str, String str2, String str3, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Date date, Integer num7, Integer num8, String str4, String str5, Integer num9, String str6, int i, Object obj) {
        String str7;
        Integer num10;
        Long l2 = (i & 1) != 0 ? openLinkEntity.id : l;
        long j2 = (i & 2) != 0 ? openLinkEntity.userId : j;
        Integer num11 = (i & 4) != 0 ? openLinkEntity.token : num;
        String str8 = (i & 8) != 0 ? openLinkEntity.name : str;
        String str9 = (i & 16) != 0 ? openLinkEntity.url : str2;
        String str10 = (i & 32) != 0 ? openLinkEntity.imageUrl : str3;
        Integer num12 = (i & 64) != 0 ? openLinkEntity.type : num2;
        Integer num13 = (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? openLinkEntity.memberLimit : num3;
        Integer num14 = (i & 256) != 0 ? openLinkEntity.directChatLimit : num4;
        Integer num15 = (i & 512) != 0 ? openLinkEntity.active : num5;
        Integer num16 = (i & 1024) != 0 ? openLinkEntity.expired : num6;
        Date date2 = (i & 2048) != 0 ? openLinkEntity.createdAt : date;
        Integer num17 = (i & 4096) != 0 ? openLinkEntity.viewType : num7;
        Long l3 = l2;
        Integer num18 = (i & 8192) != 0 ? openLinkEntity.pushAlert : num8;
        String str11 = (i & c.DELETED_ALL_CHAT_TYPE) != 0 ? openLinkEntity.iconUrl : str4;
        String str12 = (i & c.OPENLINK_ILLEGAL_BLIND) != 0 ? openLinkEntity.v : str5;
        Integer num19 = (i & 65536) != 0 ? openLinkEntity.searchable : num9;
        if ((i & 131072) != 0) {
            num10 = num19;
            str7 = openLinkEntity.description;
        } else {
            str7 = str6;
            num10 = num19;
        }
        return openLinkEntity.a(l3, j2, num11, str8, str9, str10, num12, num13, num14, num15, num16, date2, num17, num18, str11, str12, num10, str7);
    }

    public final OpenLinkEntity a(Long id, long userId, Integer token, String name, String url, String imageUrl, Integer type, Integer memberLimit, Integer directChatLimit, Integer active, Integer expired, Date createdAt, Integer viewType, Integer pushAlert, String iconUrl, String v, Integer searchable, String description) {
        return new OpenLinkEntity(id, userId, token, name, url, imageUrl, type, memberLimit, directChatLimit, active, expired, createdAt, viewType, pushAlert, iconUrl, v, searchable, description);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLinkEntity)) {
            return false;
        }
        OpenLinkEntity openLinkEntity = (OpenLinkEntity) other;
        return Intrinsics.e(this.id, openLinkEntity.id) && this.userId == openLinkEntity.userId && Intrinsics.e(this.token, openLinkEntity.token) && Intrinsics.e(this.name, openLinkEntity.name) && Intrinsics.e(this.url, openLinkEntity.url) && Intrinsics.e(this.imageUrl, openLinkEntity.imageUrl) && Intrinsics.e(this.type, openLinkEntity.type) && Intrinsics.e(this.memberLimit, openLinkEntity.memberLimit) && Intrinsics.e(this.directChatLimit, openLinkEntity.directChatLimit) && Intrinsics.e(this.active, openLinkEntity.active) && Intrinsics.e(this.expired, openLinkEntity.expired) && Intrinsics.e(this.createdAt, openLinkEntity.createdAt) && Intrinsics.e(this.viewType, openLinkEntity.viewType) && Intrinsics.e(this.pushAlert, openLinkEntity.pushAlert) && Intrinsics.e(this.iconUrl, openLinkEntity.iconUrl) && Intrinsics.e(this.v, openLinkEntity.v) && Intrinsics.e(this.searchable, openLinkEntity.searchable) && Intrinsics.e(this.description, openLinkEntity.description);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getDirectChatLimit() {
        return this.directChatLimit;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getExpired() {
        return this.expired;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (((l == null ? 0 : l.hashCode()) * 31) + Long.hashCode(this.userId)) * 31;
        Integer num = this.token;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.type;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.memberLimit;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.directChatLimit;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.active;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.expired;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Date date = this.createdAt;
        int iHashCode11 = (iHashCode10 + (date == null ? 0 : date.hashCode())) * 31;
        Integer num7 = this.viewType;
        int iHashCode12 = (iHashCode11 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.pushAlert;
        int iHashCode13 = (iHashCode12 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str4 = this.iconUrl;
        int iHashCode14 = (iHashCode13 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.v;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num9 = this.searchable;
        int iHashCode16 = (iHashCode15 + (num9 == null ? 0 : num9.hashCode())) * 31;
        String str6 = this.description;
        return iHashCode16 + (str6 != null ? str6.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getMemberLimit() {
        return this.memberLimit;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Integer getPushAlert() {
        return this.pushAlert;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getSearchable() {
        return this.searchable;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Integer getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Integer getViewType() {
        return this.viewType;
    }

    public String toString() {
        return "OpenLinkEntity(id=" + this.id + ", userId=" + this.userId + ", token=" + this.token + ", name=" + this.name + ", url=" + this.url + ", imageUrl=" + this.imageUrl + ", type=" + this.type + ", memberLimit=" + this.memberLimit + ", directChatLimit=" + this.directChatLimit + ", active=" + this.active + ", expired=" + this.expired + ", createdAt=" + this.createdAt + ", viewType=" + this.viewType + ", pushAlert=" + this.pushAlert + ", iconUrl=" + this.iconUrl + ", v=" + this.v + ", searchable=" + this.searchable + ", description=" + this.description + ")";
    }
}
