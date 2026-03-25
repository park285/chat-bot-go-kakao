package com.kakao.talk.drawer.model.share;

import Au.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.drawer.model.Media;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerMediaInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "Landroid/os/Parcelable;", "", "id", "LAu/c;", "contentType", "<init>", "(Ljava/lang/String;LAu/c;)V", "Lcom/kakao/talk/drawer/model/Media;", "media", "(Lcom/kakao/talk/drawer/model/Media;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "describeContents", "()I", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "D", "LAu/c;", "a", "()LAu/c;", "CREATOR", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerMediaInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String id;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final c contentType;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.model.share.DrawerMediaInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DrawerMediaInfo.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo$a;", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "", "size", "", "b", "(I)[Lcom/kakao/talk/drawer/model/share/DrawerMediaInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<DrawerMediaInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrawerMediaInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new DrawerMediaInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DrawerMediaInfo[] newArray(int size) {
            return new DrawerMediaInfo[size];
        }

        public Companion() {
        }
    }

    public DrawerMediaInfo(String str, c cVar) {
        Intrinsics.j(str, "id");
        Intrinsics.j(cVar, "contentType");
        this.id = str;
        this.contentType = cVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.id);
        dest.writeSerializable(this.contentType);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawerMediaInfo(Media media) {
        this(media.getId(), media.getContentType());
        Intrinsics.j(media, "media");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrawerMediaInfo(Parcel parcel) {
        Intrinsics.j(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        Serializable serializable = parcel.readSerializable();
        Intrinsics.h(serializable, "null cannot be cast to non-null type com.kakao.talk.drawer.model.ContentType");
        this(string, (c) serializable);
    }
}
