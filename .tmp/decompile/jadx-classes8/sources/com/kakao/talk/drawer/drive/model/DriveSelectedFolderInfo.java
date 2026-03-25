package com.kakao.talk.drawer.drive.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/kakao/talk/drawer/drive/model/DriveSelectedFolderInfo;", "Landroid/os/Parcelable;", "Lcom/kakao/talk/drawer/drive/model/CloudFolderPath;", "selectedFolder", "", "folderPathList", "<init>", "(Lcom/kakao/talk/drawer/drive/model/CloudFolderPath;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "Lcom/kakao/talk/drawer/drive/model/CloudFolderPath;", "b", "()Lcom/kakao/talk/drawer/drive/model/CloudFolderPath;", "D", "Ljava/util/List;", "a", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DriveSelectedFolderInfo implements Parcelable {
    public static final Parcelable.Creator<DriveSelectedFolderInfo> CREATOR = new a();

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final CloudFolderPath selectedFolder;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final List<CloudFolderPath> folderPathList;

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DriveSelectedFolderInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DriveSelectedFolderInfo createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            ArrayList arrayList = null;
            CloudFolderPath cloudFolderPathCreateFromParcel = parcel.readInt() == 0 ? null : CloudFolderPath.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(CloudFolderPath.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new DriveSelectedFolderInfo(cloudFolderPathCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DriveSelectedFolderInfo[] newArray(int i) {
            return new DriveSelectedFolderInfo[i];
        }
    }

    public DriveSelectedFolderInfo(CloudFolderPath cloudFolderPath, List<CloudFolderPath> list) {
        this.selectedFolder = cloudFolderPath;
        this.folderPathList = list;
    }

    public final List<CloudFolderPath> a() {
        return this.folderPathList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CloudFolderPath getSelectedFolder() {
        return this.selectedFolder;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveSelectedFolderInfo)) {
            return false;
        }
        DriveSelectedFolderInfo driveSelectedFolderInfo = (DriveSelectedFolderInfo) other;
        return Intrinsics.e(this.selectedFolder, driveSelectedFolderInfo.selectedFolder) && Intrinsics.e(this.folderPathList, driveSelectedFolderInfo.folderPathList);
    }

    public int hashCode() {
        CloudFolderPath cloudFolderPath = this.selectedFolder;
        int iHashCode = (cloudFolderPath == null ? 0 : cloudFolderPath.hashCode()) * 31;
        List<CloudFolderPath> list = this.folderPathList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DriveSelectedFolderInfo(selectedFolder=" + this.selectedFolder + ", folderPathList=" + this.folderPathList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        CloudFolderPath cloudFolderPath = this.selectedFolder;
        if (cloudFolderPath == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cloudFolderPath.writeToParcel(dest, flags);
        }
        List<CloudFolderPath> list = this.folderPathList;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<CloudFolderPath> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
