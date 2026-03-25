package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: ls.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatKakaoGroupMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u001c\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR(\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR(\u0010!\u001a\u0004\u0018\u00010\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006\""}, d2 = {"Lls/h;", "Lls/v;", "meta", "<init>", "(Lls/h;)V", "Lorg/json/JSONObject;", "commonObj", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "toJsonObj", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "n", "()V", "", "value", "g", "I", "getGroupId", "()I", "groupId", "", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "groupName", "i", "l", "groupProfileThumbnailUrl", "m", "groupProfileUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C2935h extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int groupId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String groupName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public String groupProfileThumbnailUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public String groupProfileUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2935h(C2935h c2935h) {
        super(c2935h.getMetaType(), c2935h.getRevision(), c2935h.getContent(), 0L, 8, null);
        Intrinsics.j(c2935h, "meta");
        n();
    }

    @Override // ls.v
    public JSONObject j(JSONObject toJsonObj) {
        Intrinsics.j(toJsonObj, "toJsonObj");
        return toJsonObj;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getGroupProfileThumbnailUrl() {
        return this.groupProfileThumbnailUrl;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getGroupProfileUrl() {
        return this.groupProfileUrl;
    }

    public final void n() {
        String content = getContent();
        if (content == null || content.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(getContent());
            this.groupId = jSONObject.getInt("group_id");
            this.groupName = jSONObject.getString("group_name");
            this.groupProfileThumbnailUrl = jSONObject.getString("group_profile_thumbnail_url");
            this.groupProfileUrl = jSONObject.getString("group_profile_url");
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2935h(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "commonObj");
        n();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2935h(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        n();
    }
}
