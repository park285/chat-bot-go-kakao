package js;

import com.kakao.talk.bubble.reaction.LogMeta;
import iq.EnumC2825b;
import js.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: IChatLogMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0004¨\u0006\u001e"}, d2 = {"Ljs/h;", "", "Lorg/json/JSONObject;", "c", "()Lorg/json/JSONObject;", "e", "", "getChatRoomId", "()J", "chatRoomId", "getChatLogId", "chatLogId", "g", "linkId", "Ljs/e$b;", "getType", "()Ljs/e$b;", "type", "", "f", "()I", "typeValue", "a", "revision", "b", "extraRevision", "getContent", "content", "d", "extra", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: renamed from: js.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IChatLogMeta.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ_\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljs/h$a;", "", "<init>", "()V", "Lcom/kakao/talk/bubble/reaction/LogMeta;", "remoteMeta", "", "extraSynced", "Ljs/h;", "a", "(Lcom/kakao/talk/bubble/reaction/LogMeta;Z)Ljs/h;", "Ljs/e$b;", "type", "Lorg/json/JSONObject;", "metaJsonObject", "", "chatRoomId", "chatLogId", "linkId", "extraJsonObject", "revision", "extraRevision", "", "typeValue", "b", "(Ljs/e$b;Lorg/json/JSONObject;JJLjava/lang/Long;Lorg/json/JSONObject;JJI)Ljs/h;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: js.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IChatLogMeta.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0427a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[e.b.values().length];
                try {
                    iArr[e.b.Reaction.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[e.b.Emoticon.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public static /* synthetic */ h c(Companion companion, e.b bVar, JSONObject jSONObject, long j, long j2, Long l, JSONObject jSONObject2, long j3, long j4, int i, int i2, Object obj) {
            long j5;
            Companion companion2;
            e.b bVar2;
            JSONObject jSONObject3;
            long j6;
            long j7;
            Long l2;
            int i3;
            JSONObject jSONObject4 = (i2 & 32) != 0 ? null : jSONObject2;
            long j8 = (i2 & 64) != 0 ? 0L : j3;
            if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
                j5 = 0;
                jSONObject3 = jSONObject;
                j6 = j;
                j7 = j2;
                l2 = l;
                i3 = i;
                companion2 = companion;
                bVar2 = bVar;
            } else {
                j5 = j4;
                companion2 = companion;
                bVar2 = bVar;
                jSONObject3 = jSONObject;
                j6 = j;
                j7 = j2;
                l2 = l;
                i3 = i;
            }
            return companion2.b(bVar2, jSONObject3, j6, j7, l2, jSONObject4, j8, j5, i3);
        }

        public final h a(LogMeta remoteMeta, boolean extraSynced) {
            Intrinsics.j(remoteMeta, "remoteMeta");
            long revision = extraSynced ? remoteMeta.getRevision() : 0L;
            int i = C0427a.a[e.b.INSTANCE.a(remoteMeta.getType()).ordinal()];
            return i != 1 ? i != 2 ? new g(remoteMeta, revision) : new a(remoteMeta, revision) : new f(remoteMeta, revision);
        }

        public final h b(e.b type, JSONObject metaJsonObject, long chatRoomId, long chatLogId, Long linkId, JSONObject extraJsonObject, long revision, long extraRevision, int typeValue) {
            Intrinsics.j(type, "type");
            Intrinsics.j(metaJsonObject, "metaJsonObject");
            int i = C0427a.a[type.ordinal()];
            return i != 1 ? i != 2 ? new g(metaJsonObject, chatRoomId, chatLogId, linkId, extraJsonObject, revision, extraRevision, typeValue) : new a(metaJsonObject, chatRoomId, chatLogId, linkId, extraJsonObject, revision, extraRevision, typeValue) : new f(metaJsonObject, chatRoomId, chatLogId, linkId, extraJsonObject, revision, extraRevision, typeValue);
        }
    }

    /* JADX INFO: renamed from: a */
    long getRevision();

    /* JADX INFO: renamed from: b */
    long getExtraRevision();

    JSONObject c();

    /* JADX INFO: renamed from: d */
    JSONObject getExtra();

    JSONObject e();

    /* JADX INFO: renamed from: f */
    int getTypeValue();

    /* JADX INFO: renamed from: g */
    long getLinkId();

    long getChatLogId();

    long getChatRoomId();

    JSONObject getContent();

    e.b getType();
}
