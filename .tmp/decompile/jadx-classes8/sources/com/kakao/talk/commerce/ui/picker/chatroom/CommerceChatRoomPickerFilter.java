package com.kakao.talk.commerce.ui.picker.chatroom;

import My0.n;
import My0.o;
import Qy0.J;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerFilter;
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
/* JADX INFO: compiled from: CommerceChatRoomPickerFilter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u0000 \u00132\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;", "Landroid/os/Parcelable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NONE", "OPEN", "NORMAL", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommerceChatRoomPickerFilter implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CommerceChatRoomPickerFilter[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
    public static final Parcelable.Creator<CommerceChatRoomPickerFilter> CREATOR;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String value;

    @n("none")
    public static final CommerceChatRoomPickerFilter NONE = new CommerceChatRoomPickerFilter("NONE", 0, "none");

    @n("open")
    public static final CommerceChatRoomPickerFilter OPEN = new CommerceChatRoomPickerFilter("OPEN", 1, "open");

    @n("normal")
    public static final CommerceChatRoomPickerFilter NORMAL = new CommerceChatRoomPickerFilter("NORMAL", 2, "normal");

    /* JADX INFO: compiled from: CommerceChatRoomPickerFilter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) CommerceChatRoomPickerFilter.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<CommerceChatRoomPickerFilter> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CommerceChatRoomPickerFilter[] $values() {
        return new CommerceChatRoomPickerFilter[]{NONE, OPEN, NORMAL};
    }

    static {
        CommerceChatRoomPickerFilter[] commerceChatRoomPickerFilterArr$values = $values();
        $VALUES = commerceChatRoomPickerFilterArr$values;
        $ENTRIES = EnumEntriesKt.a(commerceChatRoomPickerFilterArr$values);
        INSTANCE = new Companion(null);
        CREATOR = new Parcelable.Creator<CommerceChatRoomPickerFilter>() { // from class: com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerFilter.a
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CommerceChatRoomPickerFilter createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return CommerceChatRoomPickerFilter.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CommerceChatRoomPickerFilter[] newArray(int i) {
                return new CommerceChatRoomPickerFilter[i];
            }
        };
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yp.a
            public final Object invoke() {
                return CommerceChatRoomPickerFilter._init_$_anonymous_();
            }
        });
    }

    private CommerceChatRoomPickerFilter(String str, int i, String str2) {
        this.value = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.commerce.ui.picker.chatroom.CommerceChatRoomPickerFilter", values(), new String[]{"none", "open", "normal"}, new Annotation[][]{null, null, null}, (Annotation[]) null);
    }

    public static EnumEntries<CommerceChatRoomPickerFilter> getEntries() {
        return $ENTRIES;
    }

    public static CommerceChatRoomPickerFilter valueOf(String str) {
        return (CommerceChatRoomPickerFilter) Enum.valueOf(CommerceChatRoomPickerFilter.class, str);
    }

    public static CommerceChatRoomPickerFilter[] values() {
        return (CommerceChatRoomPickerFilter[]) $VALUES.clone();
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
