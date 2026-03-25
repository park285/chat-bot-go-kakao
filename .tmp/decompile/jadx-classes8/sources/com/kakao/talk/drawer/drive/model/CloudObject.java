package com.kakao.talk.drawer.drive.model;

import My0.d;
import My0.l;
import My0.o;
import com.kakao.talk.drawer.drive.model.CloudFile;
import com.kakao.talk.drawer.drive.model.CloudFolder;
import com.kakao.talk.drawer.drive.model.CloudLink;
import com.kakao.talk.drawer.drive.model.CloudMemo;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: CloudObject.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@d
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0018\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\u0082\u0001\u0004 !\"#¨\u0006$"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudObject;", "", "", "u", "()Z", "", "h", "()J", "drawerId", "", "q", "()I", "sortPriority", "", "getId", "()Ljava/lang/String;", "id", "m", "parentFolderId", "getName", "name", "i", "setBookmarked", "(Z)V", "bookmarked", "b", "sourceId", "Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "c", "()Lcom/kakao/talk/drawer/drive/model/CloudSourceType;", "source", "Companion", "Lcom/kakao/talk/drawer/drive/model/CloudFile;", "Lcom/kakao/talk/drawer/drive/model/CloudFolder;", "Lcom/kakao/talk/drawer/drive/model/CloudLink;", "Lcom/kakao/talk/drawer/drive/model/CloudMemo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudObject {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/drive/model/CloudObject$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/drive/model/CloudObject;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final KSerializer<CloudObject> serializer() {
            return new l("com.kakao.talk.drawer.drive.model.CloudObject", Reflection.c(CloudObject.class), new KClass[]{Reflection.c(CloudFile.class), Reflection.c(CloudFolder.class), Reflection.c(CloudLink.class), Reflection.c(CloudMemo.class)}, new KSerializer[]{CloudFile.a.a, CloudFolder.a.a, CloudLink.a.a, CloudMemo.a.a}, new Annotation[0]);
        }
    }

    /* JADX INFO: compiled from: CloudObject.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static String a(CloudObject cloudObject) {
            String strB = cloudObject.getSourceId();
            return strB == null ? cloudObject.getId() : strB;
        }

        public static CloudSourceType b(CloudObject cloudObject) {
            CloudSourceType cloudSourceTypeC = cloudObject.getSource();
            return cloudSourceTypeC == null ? CloudSourceType.CLOUD : cloudSourceTypeC;
        }

        public static boolean c(CloudObject cloudObject) {
            return (cloudObject.getSourceId() == null || cloudObject.getSource() == null) ? false : true;
        }
    }

    /* JADX INFO: renamed from: b */
    String getSourceId();

    /* JADX INFO: renamed from: c */
    CloudSourceType getSource();

    String getId();

    String getName();

    /* JADX INFO: renamed from: h */
    long getDrawerId();

    /* JADX INFO: renamed from: i */
    boolean getBookmarked();

    /* JADX INFO: renamed from: m */
    String getParentFolderId();

    /* JADX INFO: renamed from: q */
    int getSortPriority();

    boolean u();
}
