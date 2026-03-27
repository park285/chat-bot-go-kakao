package com.kakao.talk.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DrawerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\u0010"}, d2 = {"Lcom/kakao/talk/drawer/model/FolderSort;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "CREATED", "NAME", "PROCESSED", "getTitleRes", "", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FolderSort implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FolderSort[] $VALUES;
    public static final Parcelable.Creator<FolderSort> CREATOR;
    public static final FolderSort CREATED = new FolderSort("CREATED", 0);
    public static final FolderSort NAME = new FolderSort("NAME", 1);
    public static final FolderSort PROCESSED = new FolderSort("PROCESSED", 2);

    /* JADX INFO: compiled from: DrawerType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FolderSort.values().length];
            try {
                iArr[FolderSort.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FolderSort.NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FolderSort.PROCESSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private static final /* synthetic */ FolderSort[] $values() {
        return new FolderSort[]{CREATED, NAME, PROCESSED};
    }

    static {
        FolderSort[] folderSortArr$values = $values();
        $VALUES = folderSortArr$values;
        $ENTRIES = EnumEntriesKt.a(folderSortArr$values);
        CREATOR = new Parcelable.Creator<FolderSort>() { // from class: com.kakao.talk.drawer.model.FolderSort.a
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FolderSort createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return FolderSort.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FolderSort[] newArray(int i) {
                return new FolderSort[i];
            }
        };
    }

    private FolderSort(String str, int i) {
    }

    public static EnumEntries<FolderSort> getEntries() {
        return $ENTRIES;
    }

    public static FolderSort valueOf(String str) {
        return (FolderSort) Enum.valueOf(FolderSort.class, str);
    }

    public static FolderSort[] values() {
        return (FolderSort[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int getTitleRes() throws NoWhenBranchMatchedException {
        int i = b.a[ordinal()];
        if (i == 1) {
            return 2132019254;
        }
        if (i == 2) {
            return 2132019255;
        }
        if (i == 3) {
            return 2132019256;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(name());
    }
}
