package com.kakao.talk.commerce.ui.picker.chatroom;

import My0.n;
import My0.o;
import Qy0.J;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerType;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommerceChatRoomPickerType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00122\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;", "Landroid/os/Parcelable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ALL", "GROUP", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceChatRoomPickerType implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommerceChatRoomPickerType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    public static final Parcelable.Creator<CommerceChatRoomPickerType> CREATOR;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;

    @n("all")
    public static final CommerceChatRoomPickerType ALL = new CommerceChatRoomPickerType("ALL", 0, "all");

    @n("group")
    public static final CommerceChatRoomPickerType GROUP = new CommerceChatRoomPickerType("GROUP", 1, "group");

    /* JADX INFO: compiled from: CommerceChatRoomPickerType.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) CommerceChatRoomPickerType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<CommerceChatRoomPickerType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CommerceChatRoomPickerType[] $values() {
        return new CommerceChatRoomPickerType[]{ALL, GROUP};
    }

    static {
        CommerceChatRoomPickerType[] commerceChatRoomPickerTypeArr$values = $values();
        $VALUES = commerceChatRoomPickerTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(commerceChatRoomPickerTypeArr$values);
        INSTANCE = new Companion(null);
        CREATOR = new Parcelable.Creator<CommerceChatRoomPickerType>() { // from class: com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerType.a
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CommerceChatRoomPickerType createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return CommerceChatRoomPickerType.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CommerceChatRoomPickerType[] newArray(int i) {
                return new CommerceChatRoomPickerType[i];
            }
        };
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yp.b
            public final Object invoke() {
                return CommerceChatRoomPickerType._init_$_anonymous_();
            }
        });
    }

    private CommerceChatRoomPickerType(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerType", values(), new String[]{"all", "group"}, new Annotation[][]{null, null}, (Annotation[]) null);
    }

    public static EnumEntries<CommerceChatRoomPickerType> getEntries() {
        return $ENTRIES;
    }

    public static CommerceChatRoomPickerType valueOf(String str) {
        return (CommerceChatRoomPickerType) Enum.valueOf(CommerceChatRoomPickerType.class, str);
    }

    public static CommerceChatRoomPickerType[] values() {
        return (CommerceChatRoomPickerType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(name());
    }
}
