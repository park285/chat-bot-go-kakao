package com.kakao.talk.drawer.model;

import android.os.Parcel;
import android.os.Parcelable;
import iy0.s;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerKey.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/kakao/talk/drawer/model/DrawerKey;", "Landroid/os/Parcelable;", "", "strId", "", "sortKey", "contentLogId", "<init>", "(Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "b", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "C", "Ljava/lang/String;", "h", "D", "J", "c", "()J", "E", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DrawerKey implements Parcelable {
    public static final Parcelable.Creator<DrawerKey> CREATOR = new a();
    public static final int F = 0;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String strId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final long sortKey;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final long contentLogId;

    /* JADX INFO: compiled from: DrawerKey.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<DrawerKey> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DrawerKey createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new DrawerKey(parcel.readString(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerKey[] newArray(int i) {
            return new DrawerKey[i];
        }
    }

    public DrawerKey(String str, long j, long j2) {
        Intrinsics.j(str, "strId");
        this.strId = str;
        this.sortKey = j;
        this.contentLogId = j2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getContentLogId() {
        return this.contentLogId;
    }

    public final String b() {
        return String.valueOf(this.sortKey);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getSortKey() {
        return this.sortKey;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerKey)) {
            return false;
        }
        DrawerKey drawerKey = (DrawerKey) other;
        return s.J(this.strId, drawerKey.strId, true) && this.sortKey == drawerKey.sortKey && this.contentLogId == drawerKey.contentLogId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getStrId() {
        return this.strId;
    }

    public int hashCode() {
        String lowerCase = this.strId.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        return (((lowerCase.hashCode() * 31) + Long.hashCode(this.sortKey)) * 31) + Long.hashCode(this.contentLogId);
    }

    public String toString() {
        return "DrawerKey strId: " + this.strId + " sortKey: " + this.sortKey + " contentLogId: " + this.contentLogId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(this.strId);
        dest.writeLong(this.sortKey);
        dest.writeLong(this.contentLogId);
    }

    public /* synthetic */ DrawerKey(String str, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, (i & 4) != 0 ? 0L : j2);
    }
}
