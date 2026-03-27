package com.kakao.talk.drawer.drive.model;

import My0.n;
import My0.o;
import Qy0.J;
import com.kakao.talk.drawer.drive.model.CloudObjectType;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "", "<init>", "(Ljava/lang/String;I)V", "FOLDER", "FILE", "LINK", "MEMO", "RECORDING", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudObjectType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudObjectType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @n("FOLDER")
    public static final CloudObjectType FOLDER = new CloudObjectType("FOLDER", 0);

    @n("FILE")
    public static final CloudObjectType FILE = new CloudObjectType("FILE", 1);

    @n("LINK")
    public static final CloudObjectType LINK = new CloudObjectType("LINK", 2);

    @n("MEMO")
    public static final CloudObjectType MEMO = new CloudObjectType("MEMO", 3);

    @n("RECORDING")
    public static final CloudObjectType RECORDING = new CloudObjectType("RECORDING", 4);

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudObjectType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudObjectType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) CloudObjectType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<CloudObjectType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CloudObjectType[] $values() {
        return new CloudObjectType[]{FOLDER, FILE, LINK, MEMO, RECORDING};
    }

    static {
        CloudObjectType[] cloudObjectTypeArr$values = $values();
        $VALUES = cloudObjectTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(cloudObjectTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yt.e
            public final Object invoke() {
                return CloudObjectType._init_$_anonymous_();
            }
        });
    }

    private CloudObjectType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.drawer.drive.model.CloudObjectType", values(), new String[]{"FOLDER", "FILE", "LINK", "MEMO", "RECORDING"}, new Annotation[][]{null, null, null, null, null}, (Annotation[]) null);
    }

    public static EnumEntries<CloudObjectType> getEntries() {
        return $ENTRIES;
    }

    public static CloudObjectType valueOf(String str) {
        return (CloudObjectType) Enum.valueOf(CloudObjectType.class, str);
    }

    public static CloudObjectType[] values() {
        return (CloudObjectType[]) $VALUES.clone();
    }
}
