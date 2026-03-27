package com.kakao.talk.drawer.warehouse.repository.datasource;

import Op.c;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataSourceType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "Landroid/os/Parcelable;", "<init>", "()V", "", "LOp/c;", "a", "()Ljava/util/List;", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Media", "File", "Link", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DataSourceType implements Parcelable {
    public static final Parcelable.Creator<DataSourceType> CREATOR = new a();

    /* JADX INFO: compiled from: DataSourceType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType$File;", "Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class File extends DataSourceType {
        public static final File C = new File();
        public static final Parcelable.Creator<File> CREATOR = new a();

        /* JADX INFO: compiled from: DataSourceType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<File> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final File createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return File.C;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final File[] newArray(int i) {
                return new File[i];
            }
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataSourceType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType$Link;", "Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Link extends DataSourceType {
        public static final Link C = new Link();
        public static final Parcelable.Creator<Link> CREATOR = new a();

        /* JADX INFO: compiled from: DataSourceType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Link> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Link createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return Link.C;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Link[] newArray(int i) {
                return new Link[i];
            }
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataSourceType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType$Media;", "Lcom/kakao/talk/drawer/warehouse/repository/datasource/DataSourceType;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Media extends DataSourceType {
        public static final Media C = new Media();
        public static final Parcelable.Creator<Media> CREATOR = new a();

        /* JADX INFO: compiled from: DataSourceType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Media> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Media createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                parcel.readInt();
                return Media.C;
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Media[] newArray(int i) {
                return new Media[i];
            }
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.kakao.talk.drawer.warehouse.repository.datasource.DataSourceType, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: DataSourceType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DataSourceType> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DataSourceType createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            parcel.readInt();
            return new DataSourceType();
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DataSourceType[] newArray(int i) {
            return new DataSourceType[i];
        }
    }

    public final List<c> a() {
        return Intrinsics.e(this, Media.C) ? CollectionsKt.arrayListOf(new c[]{c.Photo, c.MultiPhoto, c.Video}) : Intrinsics.e(this, File.C) ? CollectionsKt.arrayListOf(new c[]{c.File, c.Audio}) : Intrinsics.e(this, Link.C) ? CollectionsKt.arrayListOf(new c[]{c.Text}) : CollectionsKt.emptyList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeInt(1);
    }
}
