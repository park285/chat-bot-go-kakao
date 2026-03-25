package com.kakao.talk.drawer.warehouse.repository.api.data;

import L00.a1;
import Op.c;
import Pj.c0;
import Xv.h;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.util.n;
import em.t;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kw.b;
import ry0.EnumC3281b;

/* JADX INFO: compiled from: MediaFile.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bý\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u001cH\u0016¢\u0006\u0004\b-\u0010$J\u001a\u00100\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u00010.H\u0096\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00108\u001a\u0002072\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0012¢\u0006\u0004\b:\u00103J\u0010\u0010;\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b;\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010?R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010?R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010=R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010=R\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010=R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010=R\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010?R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010LR\u0014\u0010\u0015\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010?R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010=R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010=R\u0014\u0010\u0018\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010?R\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010LR\u0014\u0010\u001a\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010LR\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010?R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u001e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010=R\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010?R\u0014\u0010 \u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010?R\u0014\u0010[\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010$¨\u0006\\"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/PhotoMedia;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/MediaFile;", "LXv/h;", "", "_id", "", "_chatId", "_logId", "_authorId", "_drawerId", "_kageToken", "Lkw/b;", "_contentType", "_url", "_thumbnailUrl", "_originalFileName", "_strMimeType", "_size", "", "_width", "_height", "_duration", "_kageTokenHq", "_urlHq", "_sizeHq", "_widthHq", "_heightHq", "_durationHq", "", "_bookmarked", "_comment", "_createdAt", "_updatedAt", "<init>", "(Ljava/lang/String;JJJJLjava/lang/String;Lkw/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIIJLjava/lang/String;Ljava/lang/String;JIIJZLjava/lang/String;JJ)V", "z", "()Z", "h", "()Ljava/lang/String;", "LPj/c0;", "T", "()LPj/c0;", "LOp/c;", "x", "()LOp/c;", "k", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "toString", "A1", "Ljava/lang/String;", "B1", "J", "C1", "Q1", "V1", "X1", "i2", "Lkw/b;", "x2", "y2", "A2", "B2", "C2", "P2", "I", "Q2", "V2", "X2", "P3", "Q3", "V3", "X4", "L5", "M5", "Z", "N5", "O5", "P5", "V", "hasThumbnail", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoMedia extends MediaFile implements h {
    public static final Parcelable.Creator<PhotoMedia> CREATOR = new a();

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata and from toString */
    public final String _id;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata and from toString */
    public final String _originalFileName;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata and from toString */
    public final long _chatId;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata and from toString */
    public final String _strMimeType;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata and from toString */
    public final long _logId;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata and from toString */
    public final long _size;

    /* JADX INFO: renamed from: L5, reason: from kotlin metadata and from toString */
    public final long _durationHq;

    /* JADX INFO: renamed from: M5, reason: from kotlin metadata and from toString */
    public final boolean _bookmarked;

    /* JADX INFO: renamed from: N5, reason: from kotlin metadata and from toString */
    public final String _comment;

    /* JADX INFO: renamed from: O5, reason: from kotlin metadata and from toString */
    public final long _createdAt;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata and from toString */
    public final int _width;

    /* JADX INFO: renamed from: P3, reason: from kotlin metadata and from toString */
    public final String _urlHq;

    /* JADX INFO: renamed from: P5, reason: from kotlin metadata and from toString */
    public final long _updatedAt;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata and from toString */
    public final long _authorId;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata and from toString */
    public final int _height;

    /* JADX INFO: renamed from: Q3, reason: from kotlin metadata and from toString */
    public final long _sizeHq;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata and from toString */
    public final long _drawerId;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata and from toString */
    public final long _duration;

    /* JADX INFO: renamed from: V3, reason: from kotlin metadata and from toString */
    public final int _widthHq;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata and from toString */
    public final String _kageToken;

    /* JADX INFO: renamed from: X2, reason: from kotlin metadata and from toString */
    public final String _kageTokenHq;

    /* JADX INFO: renamed from: X4, reason: from kotlin metadata and from toString */
    public final int _heightHq;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata and from toString */
    public final b _contentType;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata and from toString */
    public final String _url;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata and from toString */
    public final String _thumbnailUrl;

    /* JADX INFO: compiled from: MediaFile.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<PhotoMedia> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PhotoMedia createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new PhotoMedia(parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), b.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readString(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PhotoMedia[] newArray(int i) {
            return new PhotoMedia[i];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMedia(String str, long j, long j2, long j3, long j4, String str2, b bVar, String str3, String str4, String str5, String str6, long j5, int i, int i2, long j6, String str7, String str8, long j7, int i3, int i4, long j8, boolean z, String str9, long j9, long j10) {
        super(str, j, j2, j3, j4, str2, bVar, str3, str4, str5, str6, j5, i, i2, j6, str7, str8, j7, i3, i4, j8, Boolean.valueOf(z), str9, j9, j10);
        Intrinsics.j(str, "_id");
        Intrinsics.j(str2, "_kageToken");
        Intrinsics.j(bVar, "_contentType");
        Intrinsics.j(str3, "_url");
        Intrinsics.j(str4, "_thumbnailUrl");
        Intrinsics.j(str5, "_originalFileName");
        Intrinsics.j(str6, "_strMimeType");
        Intrinsics.j(str7, "_kageTokenHq");
        Intrinsics.j(str8, "_urlHq");
        Intrinsics.j(str9, "_comment");
        this._id = str;
        this._chatId = j;
        this._logId = j2;
        this._authorId = j3;
        this._drawerId = j4;
        this._kageToken = str2;
        this._contentType = bVar;
        this._url = str3;
        this._thumbnailUrl = str4;
        this._originalFileName = str5;
        this._strMimeType = str6;
        this._size = j5;
        this._width = i;
        this._height = i2;
        this._duration = j6;
        this._kageTokenHq = str7;
        this._urlHq = str8;
        this._sizeHq = j7;
        this._widthHq = i3;
        this._heightHq = i4;
        this._durationHq = j8;
        this._bookmarked = z;
        this._comment = str9;
        this._createdAt = j9;
        this._updatedAt = j10;
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    public c0 T() {
        return c0.PHOTO;
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    /* JADX INFO: renamed from: V */
    public boolean getHasThumbnail() {
        String strH = H();
        return a1.a((strH == null || StringsKt__StringsKt.z0(strH)) ? null : n.t(strH, String.valueOf(getChatId()), x().getValue())) != null;
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    public boolean equals(Object other) {
        return super.equals(other);
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    public String h() {
        return t.a().i().getWarehouseModuleUtils().C(getKageToken());
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    public int hashCode() {
        return super.hashCode();
    }

    @Override // Xv.h
    public boolean k() {
        String comment = getComment();
        return !(comment == null || StringsKt__StringsKt.z0(comment));
    }

    public String toString() {
        return "PhotoMedia(_id=" + this._id + ", _chatId=" + this._chatId + ", _logId=" + this._logId + ", _authorId=" + this._authorId + ", _drawerId=" + this._drawerId + ", _kageToken=" + this._kageToken + ", _contentType=" + this._contentType + ", _url=" + this._url + ", _thumbnailUrl=" + this._thumbnailUrl + ", _originalFileName=" + this._originalFileName + ", _strMimeType=" + this._strMimeType + ", _size=" + this._size + ", _width=" + this._width + ", _height=" + this._height + ", _duration=" + this._duration + ", _kageTokenHq=" + this._kageTokenHq + ", _urlHq=" + this._urlHq + ", _sizeHq=" + this._sizeHq + ", _widthHq=" + this._widthHq + ", _heightHq=" + this._heightHq + ", _durationHq=" + this._durationHq + ", _bookmarked=" + this._bookmarked + ", _comment=" + this._comment + ", _createdAt=" + this._createdAt + ", _updatedAt=" + this._updatedAt + ")";
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this._id);
        dest.writeLong(this._chatId);
        dest.writeLong(this._logId);
        dest.writeLong(this._authorId);
        dest.writeLong(this._drawerId);
        dest.writeString(this._kageToken);
        dest.writeString(this._contentType.name());
        dest.writeString(this._url);
        dest.writeString(this._thumbnailUrl);
        dest.writeString(this._originalFileName);
        dest.writeString(this._strMimeType);
        dest.writeLong(this._size);
        dest.writeInt(this._width);
        dest.writeInt(this._height);
        dest.writeLong(this._duration);
        dest.writeString(this._kageTokenHq);
        dest.writeString(this._urlHq);
        dest.writeLong(this._sizeHq);
        dest.writeInt(this._widthHq);
        dest.writeInt(this._heightHq);
        dest.writeLong(this._durationHq);
        dest.writeInt(this._bookmarked ? 1 : 0);
        dest.writeString(this._comment);
        dest.writeLong(this._createdAt);
        dest.writeLong(this._updatedAt);
    }

    @Override // com.kakao.talk.drawer.warehouse.repository.api.data.MediaFile
    public c x() {
        return c.Photo;
    }

    @Override // Xv.h
    public boolean z() {
        return A0() == EnumC3281b.GIF;
    }
}
