package com.kakao.talk.drawer.drive.model;

import My0.n;
import My0.o;
import Qy0.J;
import com.kakao.talk.drawer.drive.model.CloudFolderType;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolderType;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "SERVICE", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudFolderType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudFolderType[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @n("NORMAL")
    public static final CloudFolderType NORMAL = new CloudFolderType("NORMAL", 0);

    @n("SERVICE")
    public static final CloudFolderType SERVICE = new CloudFolderType("SERVICE", 1);

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudFolderType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudFolderType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) CloudFolderType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<CloudFolderType> serializer() {
            return a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final /* synthetic */ CloudFolderType[] $values() {
        return new CloudFolderType[]{NORMAL, SERVICE};
    }

    static {
        CloudFolderType[] cloudFolderTypeArr$values = $values();
        $VALUES = cloudFolderTypeArr$values;
        $ENTRIES = EnumEntriesKt.a(cloudFolderTypeArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: yt.c
            public final Object invoke() {
                return CloudFolderType._init_$_anonymous_();
            }
        });
    }

    private CloudFolderType(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return J.a("com.kakao.talk.drawer.drive.model.CloudFolderType", values(), new String[]{"NORMAL", "SERVICE"}, new Annotation[][]{null, null}, (Annotation[]) null);
    }

    public static EnumEntries<CloudFolderType> getEntries() {
        return $ENTRIES;
    }

    public static CloudFolderType valueOf(String str) {
        return (CloudFolderType) Enum.valueOf(CloudFolderType.class, str);
    }

    public static CloudFolderType[] values() {
        return (CloudFolderType[]) $VALUES.clone();
    }
}
