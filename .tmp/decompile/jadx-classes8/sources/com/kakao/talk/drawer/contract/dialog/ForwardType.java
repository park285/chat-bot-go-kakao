package com.kakao.talk.drawer.contract.dialog;

import Au.F;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.activity.chatroom.picker.ForwardLinkData;
import com.kakao.talk.drawer.model.Media;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IDrawerDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "Landroid/os/Parcelable;", "ChatLogs", "PartialChatLog", "Medias", "Links", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType$ChatLogs;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType$Links;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType$Medias;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType$PartialChatLog;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ForwardType extends Parcelable {

    /* JADX INFO: compiled from: IDrawerDialog.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/drawer/contract/dialog/ForwardType$ChatLogs;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "", "", "chatLogIds", "chatRoomId", "LAu/F;", "drawerType", "<init>", "(Ljava/util/List;JLAu/F;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "Ljava/util/List;", "a", "()Ljava/util/List;", "D", "J", "b", "()J", "E", "LAu/F;", "c", "()LAu/F;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChatLogs implements ForwardType {
        public static final Parcelable.Creator<ChatLogs> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final List<Long> chatLogIds;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final long chatRoomId;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final F drawerType;

        /* JADX INFO: compiled from: IDrawerDialog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ChatLogs> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ChatLogs createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Long.valueOf(parcel.readLong()));
                }
                return new ChatLogs(arrayList, parcel.readLong(), F.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChatLogs[] newArray(int i) {
                return new ChatLogs[i];
            }
        }

        public ChatLogs(List<Long> list, long j, F f) {
            Intrinsics.j(list, "chatLogIds");
            Intrinsics.j(f, "drawerType");
            this.chatLogIds = list;
            this.chatRoomId = j;
            this.drawerType = f;
        }

        public final List<Long> a() {
            return this.chatLogIds;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getChatRoomId() {
            return this.chatRoomId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final F getDrawerType() {
            return this.drawerType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            List<Long> list = this.chatLogIds;
            dest.writeInt(list.size());
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                dest.writeLong(it.next().longValue());
            }
            dest.writeLong(this.chatRoomId);
            dest.writeString(this.drawerType.name());
        }
    }

    /* JADX INFO: compiled from: IDrawerDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/drawer/contract/dialog/ForwardType$Links;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "", "Lcom/kakao/talk/activity/chatroom/picker/ForwardLinkData;", "links", "<init>", "(Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "Ljava/util/List;", "a", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Links implements ForwardType {
        public static final Parcelable.Creator<Links> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final List<ForwardLinkData> links;

        /* JADX INFO: compiled from: IDrawerDialog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Links> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Links createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(ForwardLinkData.CREATOR.createFromParcel(parcel));
                }
                return new Links(arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Links[] newArray(int i) {
                return new Links[i];
            }
        }

        public Links(List<ForwardLinkData> list) {
            Intrinsics.j(list, "links");
            this.links = list;
        }

        public final List<ForwardLinkData> a() {
            return this.links;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            List<ForwardLinkData> list = this.links;
            dest.writeInt(list.size());
            Iterator<ForwardLinkData> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    /* JADX INFO: compiled from: IDrawerDialog.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/drawer/contract/dialog/ForwardType$Medias;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "", "Lcom/kakao/talk/drawer/model/Media;", "medias", "<init>", "(Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "Ljava/util/List;", "a", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Medias implements ForwardType {
        public static final Parcelable.Creator<Medias> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final List<Media> medias;

        /* JADX INFO: compiled from: IDrawerDialog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Medias> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Medias createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(Medias.class.getClassLoader()));
                }
                return new Medias(arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Medias[] newArray(int i) {
                return new Medias[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Medias(List<? extends Media> list) {
            Intrinsics.j(list, "medias");
            this.medias = list;
        }

        public final List<Media> a() {
            return this.medias;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            List<Media> list = this.medias;
            dest.writeInt(list.size());
            Iterator<Media> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
        }
    }

    /* JADX INFO: compiled from: IDrawerDialog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/kakao/talk/drawer/contract/dialog/ForwardType$PartialChatLog;", "Lcom/kakao/talk/drawer/contract/dialog/ForwardType;", "", "chatLogId", "chatRoomId", "", "partialPosition", "LAu/F;", "drawerType", "<init>", "(JJILAu/F;)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "C", "J", "a", "()J", "D", "b", "E", "I", "h", "F", "LAu/F;", "c", "()LAu/F;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PartialChatLog implements ForwardType {
        public static final Parcelable.Creator<PartialChatLog> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final long chatLogId;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final long chatRoomId;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final int partialPosition;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public final F drawerType;

        /* JADX INFO: compiled from: IDrawerDialog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<PartialChatLog> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PartialChatLog createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new PartialChatLog(parcel.readLong(), parcel.readLong(), parcel.readInt(), F.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PartialChatLog[] newArray(int i) {
                return new PartialChatLog[i];
            }
        }

        public PartialChatLog(long j, long j2, int i, F f) {
            Intrinsics.j(f, "drawerType");
            this.chatLogId = j;
            this.chatRoomId = j2;
            this.partialPosition = i;
            this.drawerType = f;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getChatLogId() {
            return this.chatLogId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getChatRoomId() {
            return this.chatRoomId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final F getDrawerType() {
            return this.drawerType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getPartialPosition() {
            return this.partialPosition;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeLong(this.chatLogId);
            dest.writeLong(this.chatRoomId);
            dest.writeInt(this.partialPosition);
            dest.writeString(this.drawerType.name());
        }
    }
}
