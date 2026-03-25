package cs;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusicHistorySongEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001d\u001a\u0004\b(\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b*\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001c\u0010/R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b2\u0010'R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00106\u001a\u0004\b+\u00107R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u00108\u001a\u0004\b0\u00109R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u001d\u001a\u0004\b-\u0010\u001fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b:\u0010\u001fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b,\u0010'¨\u0006;"}, d2 = {"Lcs/w;", "", "", "songId", "songName", "songUrl", "", "duration", "albumId", "albumName", "albumUrl", "albumThumbnailUrl", "artistId", "artistName", "", "adult", "songCache", "songFileLength", "", "songOrder", "Ljava/util/Date;", "createAt", "playCount", "menuId", "v", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;ILjava/util/Date;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "a", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "b", "p", "c", "r", "d", "Ljava/lang/Long;", "i", "()Ljava/lang/Long;", "e", "f", "g", "h", "j", "k", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "l", "m", "n", "I", "q", "()I", "Ljava/util/Date;", "()Ljava/util/Date;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "s", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String songId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String songName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String songUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Long duration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String albumId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String albumName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String albumUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String albumThumbnailUrl;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String artistId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final String artistName;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Boolean adult;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String songCache;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Long songFileLength;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int songOrder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Date createAt;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Integer playCount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final String menuId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Long id;

    public w(String str, String str2, String str3, Long l, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, Long l2, int i, Date date, Integer num, String str11, String str12, Long l3) {
        Intrinsics.j(str, "songId");
        Intrinsics.j(date, "createAt");
        this.songId = str;
        this.songName = str2;
        this.songUrl = str3;
        this.duration = l;
        this.albumId = str4;
        this.albumName = str5;
        this.albumUrl = str6;
        this.albumThumbnailUrl = str7;
        this.artistId = str8;
        this.artistName = str9;
        this.adult = bool;
        this.songCache = str10;
        this.songFileLength = l2;
        this.songOrder = i;
        this.createAt = date;
        this.playCount = num;
        this.menuId = str11;
        this.v = str12;
        this.id = l3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getAdult() {
        return this.adult;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAlbumId() {
        return this.albumId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAlbumName() {
        return this.albumName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getAlbumThumbnailUrl() {
        return this.albumThumbnailUrl;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAlbumUrl() {
        return this.albumUrl;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getArtistId() {
        return this.artistId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getArtistName() {
        return this.artistName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Date getCreateAt() {
        return this.createAt;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getMenuId() {
        return this.menuId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getPlayCount() {
        return this.playCount;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSongCache() {
        return this.songCache;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Long getSongFileLength() {
        return this.songFileLength;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSongId() {
        return this.songId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSongName() {
        return this.songName;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getSongOrder() {
        return this.songOrder;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getSongUrl() {
        return this.songUrl;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getV() {
        return this.v;
    }
}
