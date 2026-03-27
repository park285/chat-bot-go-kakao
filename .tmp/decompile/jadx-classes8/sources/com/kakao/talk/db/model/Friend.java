package com.kakao.talk.db.model;

import FR.b;
import HU.f;
import IZ.I;
import IZ.W1;
import IZ.e1;
import L00.T2;
import Lp.d;
import QA.A;
import QA.u;
import Qr.BlockedUser;
import Qr.UserAddModelFromExpertProfile;
import Qr.UserAddOrUpdateModel;
import Qr.UserAddOrUpdateModelFromMember;
import Qr.f;
import Qr.w;
import Ry0.b;
import Sr.UserProfile;
import Vh.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.application.App;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import com.kakao.talk.openlink.db.model.OpenLinkProfile;
import com.kakao.talk.openlink.model.OpenChatMemberField;
import com.kakao.talk.plusfriend.model.PlusFriendProfile;
import com.kakao.talk.util.PhoneNumberUtils;
import cq.ChatInfoMember;
import cq.Member;
import cs.F;
import cs.p;
import cs.z;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONArray;
import org.json.JSONException;
import ry0.C0989d;
import ry0.C1089n;
import ry0.C1139f;
import ry0.C2542c;
import ry0.C2543d;
import ry0.InterfaceC1082g;
import ry0.InterfaceC1084i;
import ry0.InterfaceC1088m;
import ry0.InterfaceC1137e;
import yM.t;

/* JADX INFO: compiled from: Friend.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\ba\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\b\u0017\u0018\u0000 Ê\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u009c\u0002B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006B5\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0005\u0010\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0005\u0010\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0005\u0010\u0019B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u0005\u0010\u001cB\u0011\b\u0012\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u0005\u0010\u001fB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010!B\u0011\b\u0016\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b\u0005\u0010$B\u0011\b\u0016\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b\u0005\u0010'B\u0011\b\u0016\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b\u0005\u0010*B\u0019\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010.B)\b\u0016\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010/\u001a\u00020\u000e\u0012\u0006\u0010-\u001a\u00020\u0007\u0012\u0006\u00100\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u00101B\u0011\b\u0016\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b\u0005\u00104B)\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u00106J\u001a\u00109\u001a\u0002082\b\u00107\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u0002082\u0006\u0010 \u001a\u00020+H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010\u0006J\u0019\u0010?\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u0002082\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bA\u0010\u001fJ\u0018\u0010B\u001a\u0002082\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u0002082\b\u0010D\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bE\u0010@J\u0015\u0010F\u001a\u0002082\u0006\u0010)\u001a\u00020(¢\u0006\u0004\bF\u0010*J\r\u0010G\u001a\u000208¢\u0006\u0004\bG\u0010\u0006J\u0015\u0010I\u001a\u0002082\u0006\u0010H\u001a\u00020\u000e¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u0002082\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bK\u0010@J\u0015\u0010L\u001a\u0002082\u0006\u0010 \u001a\u00020+¢\u0006\u0004\bL\u0010<J\u0015\u0010N\u001a\u0002082\u0006\u0010 \u001a\u00020M¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0007¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020R2\u0006\u00100\u001a\u00020\u0007¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u0002082\u0006\u0010U\u001a\u00020\u000e¢\u0006\u0004\bV\u0010JJ\u0015\u0010Y\u001a\u0002082\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u000208¢\u0006\u0004\b[\u0010\u0006J\r\u0010\\\u001a\u000208¢\u0006\u0004\b\\\u0010\u0006J\u0015\u0010^\u001a\u0002082\u0006\u0010#\u001a\u00020]¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u0002082\u0006\u0010#\u001a\u00020`¢\u0006\u0004\ba\u0010bJ\u0015\u0010d\u001a\u0002082\u0006\u0010#\u001a\u00020c¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\u0002082\u0006\u0010#\u001a\u00020f¢\u0006\u0004\bg\u0010hJ\u0015\u0010k\u001a\u0002082\u0006\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u000208¢\u0006\u0004\bm\u0010\u0006J\u0015\u0010o\u001a\u0002082\u0006\u0010n\u001a\u00020\u000e¢\u0006\u0004\bo\u0010JJ\r\u0010p\u001a\u000208¢\u0006\u0004\bp\u0010\u0006J\u0017\u0010q\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bq\u0010@J\u001a\u0010t\u001a\u00020\u000e2\b\u0010s\u001a\u0004\u0018\u00010rH\u0096\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020RH\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020RH\u0016¢\u0006\u0004\bx\u0010wJ\u001f\u0010{\u001a\u0002082\u0006\u0010y\u001a\u00020%2\u0006\u0010z\u001a\u00020RH\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\tH\u0016¢\u0006\u0004\b}\u0010~R-\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u007f\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R)\u0010\u008b\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R(\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R3\u0010\u0096\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010~\"\u0005\b\u0095\u0001\u0010@R2\u0010V\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u0097\u0001\u0010\u0093\u0001\u001a\u0005\b\u0098\u0001\u0010~\"\u0005\b\u0099\u0001\u0010@R,\u0010\u009c\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0002@BX\u0082\u000e¢\u0006\u000f\n\u0006\b\u009a\u0001\u0010\u0093\u0001\"\u0005\b\u009b\u0001\u0010@R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010¢\u0001R\u001c\u0010§\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R)\u0010«\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¨\u0001\u0010\u0093\u0001\u001a\u0005\b©\u0001\u0010~\"\u0005\bª\u0001\u0010@R.\u0010\n\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b¬\u0001\u0010\u0093\u0001\u001a\u0005\b\u00ad\u0001\u0010~\"\u0005\b®\u0001\u0010@R3\u0010²\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b¯\u0001\u0010\u0093\u0001\u001a\u0005\b°\u0001\u0010~\"\u0005\b±\u0001\u0010@R2\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b³\u0001\u0010\u0093\u0001\u001a\u0005\b´\u0001\u0010~\"\u0005\bµ\u0001\u0010@R3\u0010·\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u0093\u0001\u001a\u0005\b¨\u0001\u0010~\"\u0005\b¶\u0001\u0010@R3\u0010»\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010\u0093\u0001\u001a\u0005\b¹\u0001\u0010~\"\u0005\bº\u0001\u0010@R)\u0010¿\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010\u0093\u0001\u001a\u0005\b½\u0001\u0010~\"\u0005\b¾\u0001\u0010@R)\u0010Ã\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010\u0086\u0001\u001a\u0006\bÁ\u0001\u0010\u0088\u0001\"\u0006\bÂ\u0001\u0010\u008a\u0001R(\u0010Æ\u0001\u001a\u00020R2\u0006\u0010\u007f\u001a\u00020R8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÄ\u0001\u0010\u009e\u0001\u001a\u0005\bÅ\u0001\u0010wR0\u0010Ë\u0001\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÇ\u0001\u0010\u00ad\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0005\bÊ\u0001\u0010JR(\u0010Ï\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÌ\u0001\u0010\u00ad\u0001\u001a\u0006\bÍ\u0001\u0010É\u0001\"\u0005\bÎ\u0001\u0010JR3\u0010Ò\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0016\n\u0006\bÐ\u0001\u0010\u0093\u0001\u001a\u0005\b¥\u0001\u0010~\"\u0005\bÑ\u0001\u0010@R3\u0010Ú\u0001\u001a\u00030Ó\u00012\u0007\u0010\u007f\u001a\u00030Ó\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R1\u0010Ý\u0001\u001a\u00020\u00072\u0006\u0010\u007f\u001a\u00020\u00078\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\bÛ\u0001\u0010\u0086\u0001\u001a\u0006\b\u0097\u0001\u0010\u0088\u0001\"\u0006\bÜ\u0001\u0010\u008a\u0001R(\u0010n\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u00ad\u0001\u001a\u0006\bÞ\u0001\u0010É\u0001R\u001e\u0010â\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070ß\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R2\u0010ä\u0001\u001a\u0004\u0018\u00010\t2\b\u0010\u007f\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0015\n\u0005\bm\u0010\u0093\u0001\u001a\u0005\b\u009a\u0001\u0010~\"\u0005\bã\u0001\u0010@R)\u0010ç\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u0086\u0001\u001a\u0006\bå\u0001\u0010\u0088\u0001\"\u0006\bæ\u0001\u0010\u008a\u0001R(\u0010ê\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÎ\u0001\u0010\u00ad\u0001\u001a\u0006\bè\u0001\u0010É\u0001\"\u0005\bé\u0001\u0010JR(\u0010î\u0001\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bë\u0001\u0010\u009e\u0001\u001a\u0005\b\u0086\u0001\u0010w\"\u0006\bì\u0001\u0010í\u0001R)\u0010ñ\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bï\u0001\u0010\u0086\u0001\u001a\u0006\bÔ\u0001\u0010\u0088\u0001\"\u0006\bð\u0001\u0010\u008a\u0001R)\u0010ó\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010\u0086\u0001\u001a\u0006\bÐ\u0001\u0010\u0088\u0001\"\u0006\bò\u0001\u0010\u008a\u0001R)\u0010ö\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bð\u0001\u0010\u0086\u0001\u001a\u0006\bô\u0001\u0010\u0088\u0001\"\u0006\bõ\u0001\u0010\u008a\u0001R(\u00105\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u0093\u0001\u001a\u0005\b\u0085\u0001\u0010~\"\u0005\b÷\u0001\u0010@R)\u0010û\u0001\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bø\u0001\u0010\u0093\u0001\u001a\u0005\bù\u0001\u0010~\"\u0005\bú\u0001\u0010@R(\u0010U\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000e8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u00ad\u0001\u001a\u0006\bà\u0001\u0010É\u0001R'\u0010þ\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bo\u0010\u00ad\u0001\u001a\u0006\bü\u0001\u0010É\u0001\"\u0005\bý\u0001\u0010JR'\u0010D\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020\t8F@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÿ\u0001\u0010\u0093\u0001\u001a\u0005\b\u0080\u0002\u0010~R&\u0010\u0082\u0002\u001a\u00020\t8V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\bk\u0010\u0093\u0001\u001a\u0005\b\u0081\u0002\u0010~\"\u0005\bë\u0001\u0010@R)\u0010\u0086\u0002\u001a\u0004\u0018\u00010\t8V@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b\u0083\u0002\u0010\u0093\u0001\u001a\u0005\b\u0084\u0002\u0010~\"\u0005\b\u0085\u0002\u0010@R)\u0010\u008b\u0002\u001a\u00020W2\u0006\u0010\u007f\u001a\u00020W8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0087\u0002\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R(\u0010\u008f\u0002\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008c\u0002\u0010\u00ad\u0001\u001a\u0006\b\u008d\u0002\u0010É\u0001\"\u0005\b\u008e\u0002\u0010JR(\u0010\u0091\u0002\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0002\u0010\u00ad\u0001\u001a\u0006\b\u0091\u0002\u0010É\u0001\"\u0005\b\u0092\u0002\u0010JR\u0017\u0010\u0094\u0002\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0093\u0002\u0010É\u0001R\u0015\u0010\u0096\u0002\u001a\u00030\u009d\u00018F¢\u0006\b\u001a\u0006\bÄ\u0001\u0010\u0095\u0002R\u0015\u0010\u0099\u0002\u001a\u00030¡\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0015\u0010\u009b\u0002\u001a\u00030¤\u00018F¢\u0006\b\u001a\u0006\bÌ\u0001\u0010\u009a\u0002R\u0013\u0010\u009d\u0002\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u009c\u0002\u0010~R\u0014\u0010\u009f\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b\u009e\u0002\u0010É\u0001R\u0016\u0010¡\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b \u0002\u0010~R\u0014\u0010£\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¢\u0002\u0010É\u0001R\u0014\u0010¥\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¤\u0002\u0010É\u0001R\u0014\u0010§\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¦\u0002\u0010É\u0001R\u0013\u0010/\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¨\u0002\u0010É\u0001R\u0014\u0010ª\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b©\u0002\u0010É\u0001R\u0014\u0010¬\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b«\u0002\u0010É\u0001R\u0014\u0010®\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b\u00ad\u0002\u0010É\u0001R\u0014\u0010°\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¯\u0002\u0010É\u0001R\u0014\u0010²\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b±\u0002\u0010É\u0001R\u0014\u0010³\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¬\u0001\u0010É\u0001R\u0014\u0010µ\u0002\u001a\u00020\u00078F¢\u0006\b\u001a\u0006\b´\u0002\u0010\u0088\u0001R\u0014\u0010·\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¶\u0002\u0010É\u0001R\u0014\u0010¹\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¸\u0002\u0010É\u0001R\u0014\u0010»\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\bº\u0002\u0010É\u0001R(\u0010¾\u0002\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b¼\u0002\u0010É\u0001\"\u0005\b½\u0002\u0010JR\u0014\u0010À\u0002\u001a\u00020\u000e8F¢\u0006\b\u001a\u0006\b¿\u0002\u0010É\u0001R\u0017\u0010Ä\u0002\u001a\u0005\u0018\u00010Á\u00028F¢\u0006\b\u001a\u0006\bÂ\u0002\u0010Ã\u0002R\u0017\u0010Æ\u0002\u001a\u0005\u0018\u00010Á\u00028F¢\u0006\b\u001a\u0006\bÅ\u0002\u0010Ã\u0002R\u001b\u0010É\u0002\u001a\t\u0012\u0004\u0012\u00020\u00070Ç\u00028F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010È\u0002¨\u0006Ë\u0002"}, d2 = {"Lcom/kakao/talk/db/model/Friend;", "Landroid/os/Parcelable;", "LUr/i;", "LUr/m;", "LUr/g;", "<init>", "()V", "", "userId", "", "nickName", "profileImageUrl", "LQr/w;", "type", "", "isPlusMember", "(JLjava/lang/String;Ljava/lang/String;LQr/w;Z)V", "Lmn/a;", "attachment", "(Lmn/a;)V", "Lcs/p;", "friendEntity", "(Lcs/p;)V", "Lcs/F;", "recommendedUserEntity", "(Lcs/F;)V", "Lcs/z;", "entity", "(Lcs/z;)V", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "userDto", "(Lcom/kakao/talk/core/user/data/remote/model/UserDto;)V", "member", "(Lcom/kakao/talk/db/model/Friend;)V", "LQr/n;", "model", "(LQr/n;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "Lcom/kakao/talk/openlink/db/model/OpenLinkProfile;", "openLinkProfile", "(Lcom/kakao/talk/openlink/db/model/OpenLinkProfile;)V", "Lcq/i;", "locoMember", "openLinkId", "(Lcq/i;J)V", "isPlusFriend", "chatId", "(Lcq/i;ZJJ)V", "LQr/a;", "blockedUser", "(LQr/a;)V", "accessPermit", "(JLjava/lang/String;Ljava/lang/String;)V", "userPhoneNumber", "", "p2", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L1", "(Lcq/i;)V", "A", "involvedChatIdsString", "J1", "(Ljava/lang/String;)V", "o2", "E2", "(Lcom/kakao/talk/core/user/data/remote/model/UserDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoneNumber", "z2", "D2", "w", "hidden", "q", "(Z)V", "f1", "e1", "Lcq/c;", "c1", "(Lcq/c;)V", "m", "(J)Z", "", "g1", "(J)I", "isPurged", "v", "Lcom/kakao/talk/openlink/model/OpenChatMemberField;", "field", "U1", "(Lcom/kakao/talk/openlink/model/OpenChatMemberField;)V", "x", "z", "LQr/o$a;", "v2", "(LQr/o$a;)V", "LQr/r;", "w2", "(LQr/r;)V", "LQA/u$a;", "r2", "(LQA/u$a;)V", "LQA/A;", "u2", "(LQA/A;)V", "LSr/a;", "userProfile", "A2", "(LSr/a;)V", "i1", "isHidden", "x2", "E1", "K1", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "describeContents", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "value", "C", "Ljava/lang/Long;", "l0", "()Ljava/lang/Long;", "primaryKey", "D", "J", "P", "()J", "F1", "(J)V", "id", "E", "LQr/w;", "v0", "()LQr/w;", "i2", "(LQr/w;)V", "F", "Ljava/lang/String;", "getVBoard", "n2", "vBoard", "G", "getV", "l2", "H", "x1", "ext", "Lgs/d;", "I", "Lgs/d;", "jvField", "Lcom/kakao/talk/db/model/a;", "Lcom/kakao/talk/db/model/a;", "jExtField", "Lgs/c;", "K", "Lgs/c;", "jBoardField", "L", "getUuid", "k2", "uuid", "M", "Z", "S1", "N", "i0", "W1", "phoneticName", "O", "getProfileImageUrl", "d2", "D1", "fullProfileImageUrl", "Q", "d0", "V1", "originalProfileImageUrl", "R", "s0", "f2", "statusMessage", "S", "j0", "c2", "plusDirectChatId", "T", "k0", "position", "U", "C0", "()Z", "q1", "isBrandNew", "V", "K0", "y1", "isFavorite", "W", "C1", "friendNickname", "LLp/d;", "X", "LLp/d;", "w0", "()LLp/d;", "j2", "(LLp/d;)V", "userType", "Y", "o1", "accountId", "N0", "", "V0", "Ljava/util/Set;", "involvedChatIds", "r1", "contactName", "e", "s1", "createdAt", "F0", "t1", "isDirty", "A1", "w1", "(I)V", "encryptType", "B1", "Q1", "newBadgeUpdatedAt", "P1", "newBadgeSeenAt", "q0", "e2", "statusActionToken", "k1", "X1", "getAccessPermitInAttachment", "n1", "accessPermitInAttachment", "b1", "h2", "isSuspended", "y2", "f0", "i", "filterKeyword", "B2", "c", "b2", "phoneticNameForSorting", "C2", "Lcom/kakao/talk/openlink/model/OpenChatMemberField;", "a0", "()Lcom/kakao/talk/openlink/model/OpenChatMemberField;", "openLinkField", "P2", "a1", "g2", "isSuspectedImpostorForDb", "Q2", "isVerifiedCreator", "setVerifiedCreator", "D0", "isBrandNewIgnored", "()Lgs/d;", "jv", "x0", "()Lcom/kakao/talk/db/model/a;", "vExt", "()Lgs/c;", "jvBoard", "b", "displayName", "u", "isMe", "k", "idForFavorite", "E0", "isDeactivated", "A0", "isAvailable", "M0", "isFriend", "T0", "H0", "isExpert", "z0", "isAbleToAddFriendViaLoco", "B0", "isBadgeUpdated", "Q0", "isNewBadgeUpdatedFriend", "P0", "isNewBadgeSeenFriend", "hasProfileLinkId", "b0", "openLinkProfileLinkId", "W0", "isReportedForOpenLink", "S0", "isOpenLinkStaff", "R0", "isOpenLinkBot", "O0", "N1", "isMemorial", "Y0", "isSuspectedImpostor", "", "o0", "()Ljava/lang/CharSequence;", "spannableStatusMessage", "p0", "spannableStatusMessageWithoutLinebreak", "", "()Ljava/util/Set;", "involvedChatIdSet", "V2", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public class Friend implements Parcelable, InterfaceC1084i, InterfaceC1088m, InterfaceC1082g {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public int encryptType;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public String filterKeyword;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public long newBadgeUpdatedAt;

    /* JADX INFO: renamed from: B2, reason: from kotlin metadata */
    public String phoneticNameForSorting;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Long primaryKey;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public long newBadgeSeenAt;

    /* JADX INFO: renamed from: C2, reason: from kotlin metadata */
    public OpenChatMemberField openLinkField;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public long id;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public w type;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public String vBoard;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public String v;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String ext;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public C2543d jvField;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public FriendExtField jExtField;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public C2542c jBoardField;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public String uuid;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public String nickName;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public String phoneticName;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public String profileImageUrl;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public String fullProfileImageUrl;

    /* JADX INFO: renamed from: P2, reason: from kotlin metadata */
    public boolean isSuspectedImpostorForDb;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public String originalProfileImageUrl;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public long statusActionToken;

    /* JADX INFO: renamed from: Q2, reason: from kotlin metadata */
    public boolean isVerifiedCreator;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public String statusMessage;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public long plusDirectChatId;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public int position;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public boolean isBrandNew;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public boolean isFavorite;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public final Set<Long> involvedChatIds;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public String accessPermit;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public String friendNickname;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public d userType;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    public String accessPermitInAttachment;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public long accountId;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public boolean isHidden;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public String contactName;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public boolean isPurged;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public long createdAt;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public boolean isSuspended;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean isDirty;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public String phoneNumber;

    /* JADX INFO: renamed from: V2, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X2 = 8;

    @JvmField
    public static final Parcelable.Creator<?> CREATOR = new a();

    /* JADX INFO: compiled from: Friend.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/kakao/talk/db/model/Friend$a", "Landroid/os/Parcelable$Creator;", "Lcom/kakao/talk/db/model/Friend;", "Landroid/os/Parcel;", "source", "a", "(Landroid/os/Parcel;)Lcom/kakao/talk/db/model/Friend;", "", "size", "", "b", "(I)[Lcom/kakao/talk/db/model/Friend;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<Friend> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Friend createFromParcel(Parcel source) {
            Intrinsics.j(source, "source");
            try {
                return new Friend(source);
            } catch (JSONException unused) {
                return null;
            }
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Friend[] newArray(int size) {
            return new Friend[size];
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.Friend$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Friend.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u000bJ\u0015\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010 R\u0018\u0010#\u001a\u0006\u0012\u0002\b\u00030\"8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/kakao/talk/db/model/Friend$b;", "", "<init>", "()V", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "Lcom/kakao/talk/db/model/Friend;", "f", "(Lcom/kakao/talk/core/user/data/remote/model/UserDto;)Lcom/kakao/talk/db/model/Friend;", "", "userId", "d", "(J)Lcom/kakao/talk/db/model/Friend;", "LOK/a;", "feedMember", "e", "(JLOK/a;)Lcom/kakao/talk/db/model/Friend;", "", "nickName", "accessPermit", "b", "(JLjava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/db/model/Friend;", "a", "Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;", "profile", "c", "(Lcom/kakao/talk/plusfriend/model/PlusFriendProfile;)Lcom/kakao/talk/db/model/Friend;", "", "NO_VALID_VALUE", "I", "RESERVED_DIGITAL_ITEM_DEMO", "J", "FULL_PROFILE_IMAGE_REPO_CATEGORY", "Ljava/lang/String;", "ORIGINAL_PROFILE_IMAGE_REPO_CATEGORY", "Landroid/os/Parcelable$Creator;", "CREATOR", "Landroid/os/Parcelable$Creator;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Friend a(long userId) {
            Friend friend = new Friend(userId, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
            friend.S1(App.I.a().getString(2132017875));
            friend.d2(T2.a(2131233112));
            return friend;
        }

        public final Friend b(long userId, String nickName, String accessPermit) {
            Intrinsics.j(nickName, "nickName");
            return new Friend(userId, nickName, accessPermit, (DefaultConstructorMarker) null);
        }

        public final Friend c(PlusFriendProfile profile) {
            Intrinsics.j(profile, "profile");
            Friend friend = new Friend();
            friend.F1(profile.getProfileId());
            if (profile.getProfileImage() != null) {
                friend.d2(profile.getProfileImage().getUrl());
                friend.D1(profile.getProfileImage().getUrl());
            }
            friend.f2(profile.getIntroMessage());
            friend.r1(profile.getName());
            friend.i2(w.UNDEFINED);
            friend.j2(d.PLUS_FRIEND);
            if (!StringsKt__StringsKt.z0(profile.getUuid())) {
                friend.k2(profile.getUuid());
            }
            return friend;
        }

        public final Friend d(long userId) {
            return new Friend(userId, (String) null, (String) null, 6, (DefaultConstructorMarker) null);
        }

        public final Friend e(long userId, OK.a feedMember) {
            return new Friend(userId, feedMember != null ? feedMember.b() : null, (String) null, 4, (DefaultConstructorMarker) null);
        }

        public final Friend f(UserDto userDto) {
            Intrinsics.j(userDto, "<this>");
            return new Friend(userDto, (DefaultConstructorMarker) null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Friend.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.Friend", f = "Friend.kt", l = {827}, m = "updateContact")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return Friend.this.p2(null, this);
        }
    }

    public /* synthetic */ Friend(long j, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2);
    }

    public final void A() {
        if (w.INSTANCE.b(this.type) || u()) {
            return;
        }
        n2(null);
    }

    public final boolean A0() {
        return (G.a(App.I.a()).i().a(this.id) || E0()) ? false : true;
    }

    public void A1(String str) {
        Intrinsics.j(str, "<set-?>");
        this.filterKeyword = str;
    }

    public final void A2(UserProfile userProfile) {
        Intrinsics.j(userProfile, "userProfile");
        V().g(userProfile.getProfileId());
        C2542c c2542cV = V();
        String profileAction = userProfile.getProfileAction();
        c2542cV.f(profileAction != null ? I.e(profileAction) : null);
    }

    public final boolean B0() {
        if (T0()) {
            return false;
        }
        long j = this.newBadgeUpdatedAt;
        return j != 0 && (j * ((long) 1000)) + 86400000 > System.currentTimeMillis();
    }

    public final boolean C0() {
        return this.isBrandNew && !E0() && M0() && !this.isSuspended;
    }

    public final void C1(String str) {
        this.friendNickname = str;
        b2(null);
        A1(new String());
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getAccessPermit() {
        return this.accessPermit;
    }

    public final boolean D0() {
        Object objB;
        JSONArray jSONArrayV0 = f.a.v0();
        int length = jSONArrayV0.length();
        for (int i = 0; i < length; i++) {
            try {
                Result.Companion companion = Result.D;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (this.id == jSONArrayV0.getLong(i)) {
                return true;
            }
            objB = Result.b(Unit.a);
            Result.e(objB);
        }
        return false;
    }

    public final void D1(String str) {
        String str2 = null;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            str2 = str;
        }
        this.fullProfileImageUrl = str2;
    }

    public final void D2(OpenLinkProfile openLinkProfile) throws JSONException {
        Intrinsics.j(openLinkProfile, "openLinkProfile");
        try {
            this.id = openLinkProfile.x();
            b.c(this, openLinkProfile);
            OpenLinkProfile.b bVar = OpenLinkProfile.O;
            d2(bVar.a(openLinkProfile.getType(), openLinkProfile.i()));
            D1(bVar.a(openLinkProfile.getType(), openLinkProfile.h()));
            V1(bVar.a(openLinkProfile.getType(), openLinkProfile.q()));
            this.statusMessage = null;
            C1(null);
            S1(StringsKt__StringsKt.K1(openLinkProfile.s()).toString());
            this.userType = d.NORMAL;
            this.type = bVar.b(openLinkProfile);
            A();
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
        } catch (Exception unused) {
            if (!E0()) {
                throw new JSONException("putCommonReadable failed.");
            }
        }
    }

    public final boolean E0() {
        return this.type == w.Deactivated;
    }

    public final void E1() {
        this.isHidden = true;
        this.isFavorite = false;
    }

    public final Object E2(UserDto userDto, Continuation<? super Unit> continuation) {
        boolean zE0;
        try {
            o2(userDto);
        } finally {
            if (!zE0) {
            }
        }
        if (W1.a.a()) {
            return Unit.a;
        }
        Object objP2 = p2(userDto.getPhoneNumber(), continuation);
        return objP2 == rx0.a.f() ? objP2 : Unit.a;
    }

    /* JADX INFO: renamed from: F0, reason: from getter */
    public final boolean getIsDirty() {
        return this.isDirty;
    }

    public final void F1(long j) {
        this.id = j;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getContactName() {
        return this.contactName;
    }

    public final boolean H0() {
        return this.userType == d.EXPERT;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final int getEncryptType() {
        return this.encryptType;
    }

    public final void J1(String involvedChatIdsString) {
        Object objB;
        if (involvedChatIdsString == null) {
            return;
        }
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONArray(involvedChatIdsString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                this.involvedChatIds.add(Long.valueOf(jSONArray.getLong(i)));
            }
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getFriendNickname() {
        return this.friendNickname;
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public final boolean getIsFavorite() {
        return this.isFavorite;
    }

    public final void K1(String involvedChatIdsString) {
        Object objB;
        if (involvedChatIdsString == null) {
            this.involvedChatIds.clear();
            return;
        }
        try {
            Result.Companion companion = Result.D;
            JSONArray jSONArray = new JSONArray(involvedChatIdsString);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                this.involvedChatIds.add(Long.valueOf(jSONArray.getLong(i)));
            }
            objB = Result.b(Unit.a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Result.e(objB);
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getFullProfileImageUrl() {
        return this.fullProfileImageUrl;
    }

    public final void L1(Member member) {
        if (member.getType() == 9) {
            this.type = w.Deactivated;
            return;
        }
        if (member.getType() == 1000) {
            this.type = w.OpenProfile;
            A();
            b.d(this, member);
        } else {
            if (member.getType() == 100) {
                this.type = w.FriendNotInContact;
                return;
            }
            if (member.getType() == -100) {
                this.type = w.Unknown;
                A();
            } else {
                if (member.getType() != -999999 || this.type.getIsCompleted()) {
                    return;
                }
                this.type = w.UNDEFINED;
            }
        }
    }

    public final boolean M() {
        return this.openLinkField.j() > 0;
    }

    public final boolean M0() {
        return (this.type.getValue() <= 0 || this.type == w.OpenProfile || this.isPurged) ? false : true;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    public final void N1(boolean z) {
        T().i(z);
    }

    public final boolean O0() {
        return T().c();
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public final boolean P0() {
        return !u() && B0() && this.newBadgeUpdatedAt <= this.newBadgeSeenAt;
    }

    public final void P1(long j) {
        this.newBadgeSeenAt = j;
    }

    public final boolean Q0() {
        return !u() && B0() && this.newBadgeUpdatedAt > this.newBadgeSeenAt;
    }

    public final void Q1(long j) {
        this.newBadgeUpdatedAt = j;
    }

    public final boolean R0() {
        return this.openLinkField.h() == 8;
    }

    public final Set<Long> S() {
        return this.involvedChatIds;
    }

    public final boolean S0() {
        return this.openLinkField.h() == 4;
    }

    public final void S1(String str) {
        Intrinsics.j(str, "value");
        this.nickName = str;
        b2(null);
        A1(new String());
    }

    public final synchronized C2543d T() {
        C2543d c2543d;
        c2543d = this.jvField;
        if (c2543d == null) {
            c2543d = new C2543d(this.v, T0());
            this.jvField = c2543d;
        }
        return c2543d;
    }

    public final boolean T0() {
        d dVar = this.userType;
        return dVar == d.PLUS_FRIEND || dVar == d.NOT_ADDIBLE_PLUS_FRIEND;
    }

    public final void U1(OpenChatMemberField field) {
        Intrinsics.j(field, "field");
        this.openLinkField = field;
    }

    public final synchronized C2542c V() {
        C2542c c2542c;
        c2542c = this.jBoardField;
        if (c2542c == null) {
            c2542c = new C2542c(this.vBoard);
            this.jBoardField = c2542c;
        }
        return c2542c;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public final boolean getIsPurged() {
        return this.isPurged;
    }

    public final void V1(String str) {
        String str2 = null;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            str2 = str;
        }
        this.originalProfileImageUrl = str2;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final long getNewBadgeSeenAt() {
        return this.newBadgeSeenAt;
    }

    public final boolean W0() {
        return this.openLinkField.l();
    }

    public final void W1(String str) {
        this.phoneticName = str;
        b2(null);
        A1(new String());
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final long getNewBadgeUpdatedAt() {
        return this.newBadgeUpdatedAt;
    }

    public final boolean Y0() {
        return (u() || M0() || C1139f.a.b(InterfaceC1137e.b.SUSPECTED_IMPOSTOR_PROFILE_DISABLED) || !this.isSuspectedImpostorForDb) ? false : true;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final OpenChatMemberField getOpenLinkField() {
        return this.openLinkField;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final boolean getIsSuspectedImpostorForDb() {
        return this.isSuspectedImpostorForDb;
    }

    public final String b() {
        if (!E0()) {
            String str = this.friendNickname;
            if (str != null) {
                if (StringsKt__StringsKt.z0(str)) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
            String str2 = this.contactName;
            if (str2 != null) {
                String str3 = StringsKt__StringsKt.z0(str2) ? null : str2;
                if (str3 != null) {
                    return str3;
                }
            }
        }
        return n50.b.b(this.nickName, new String());
    }

    public final long b0() {
        return this.openLinkField.j();
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public final boolean getIsSuspended() {
        return this.isSuspended;
    }

    public void b2(String str) {
        this.phoneticNameForSorting = str;
    }

    @Override // ry0.InterfaceC1088m
    public String c() {
        String str = this.phoneticNameForSorting;
        if (str != null) {
            return str;
        }
        String strB = n50.b.b(this.friendNickname, n50.b.b(this.phoneticName, n50.b.b(this.contactName, this.nickName)));
        if (strB.length() > 0 && C1089n.z(strB.charAt(0))) {
            if (C1089n.B(strB)) {
                strB = C1089n.t(strB);
            }
            if (C1089n.r(strB)) {
                strB = C1089n.J(strB);
            }
        }
        String lowerCase = strB.toLowerCase(Locale.ROOT);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        this.phoneticNameForSorting = lowerCase;
        return lowerCase;
    }

    public final void c1(ChatInfoMember member) {
        Intrinsics.j(member, "member");
        this.id = member.getUserId();
        if (E0()) {
            S1(App.I.a().getString(2132026088));
        } else if (this.nickName.length() > 0) {
            S1(member.getNickName());
        }
        if (member.getProfileImageUrl() != null) {
            d2(member.getProfileImageUrl());
        }
    }

    public final void c2(long j) {
        this.plusDirectChatId = j;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final String getOriginalProfileImageUrl() {
        return this.originalProfileImageUrl;
    }

    public final void d2(String str) {
        String str2 = null;
        if (str != null) {
            if (StringsKt__StringsKt.z0(str)) {
                str = null;
            }
            str2 = str;
        }
        this.profileImageUrl = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final void e1(Member member) {
        Intrinsics.j(member, "member");
        this.id = member.getUserId();
        S1(member.getNickName());
        if (member.getProfileUrl() != null) {
            d2(member.getProfileUrl());
        }
        if (member.getFullProfileUrl() != null) {
            D1(member.getFullProfileUrl());
        }
        if (member.getOriginalProfileUrl() != null) {
            V1(member.getOriginalProfileUrl());
        }
        if (member.getCountryIso() != null) {
            T().h(member.getCountryIso());
        }
        L1(member);
        if (E0()) {
            S1(App.I.a().getString(2132026088));
        } else if (member.getNickName().length() > 0) {
            S1(member.getNickName());
        }
        Long accountId = member.getAccountId();
        this.accountId = accountId != null ? accountId.longValue() : 0L;
        Integer userType = member.getUserType();
        int iIntValue = userType != null ? userType.intValue() : d.NORMAL.getValue();
        if (iIntValue >= 0) {
            this.userType = d.INSTANCE.a(iIntValue);
        }
        Boolean suspended = member.getSuspended();
        this.isSuspended = suspended != null ? suspended.booleanValue() : false;
        this.accessPermit = member.getAccessPermit();
        this.isSuspectedImpostorForDb = Intrinsics.e(member.getSuspicion(), "IMPOSTOR");
    }

    public final void e2(long j) {
        this.statusActionToken = j;
    }

    public boolean equals(Object other) {
        return (other instanceof Friend) && this.id == ((Friend) other).id;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void f1(String nickName) {
        Intrinsics.j(nickName, "nickName");
        String str = this.nickName;
        if (!StringsKt__StringsKt.z0(nickName)) {
            S1(nickName);
        }
        if (E0()) {
            S1(App.I.a().getString(2132026088));
        }
        if (Intrinsics.e(str, this.nickName)) {
            return;
        }
        this.isDirty = true;
    }

    public final void f2(String str) {
        this.statusMessage = str;
    }

    public final int g1(long chatId) {
        this.involvedChatIds.remove(Long.valueOf(chatId));
        return this.involvedChatIds.size();
    }

    public final void g2(boolean z) {
        this.isSuspectedImpostorForDb = z;
    }

    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final void h2(boolean z) {
        this.isSuspended = z;
    }

    public int hashCode() {
        return Long.hashCode(this.id);
    }

    @Override // ry0.InterfaceC1084i
    public String i() {
        if (!StringsKt__StringsKt.z0(this.filterKeyword)) {
            return this.filterKeyword;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        String phoneNumber = getPhoneNumber();
        if (StringsKt__StringsKt.z0(phoneNumber)) {
            phoneNumber = null;
        }
        if (phoneNumber != null) {
            sb.append(PhoneNumberUtils.a.k().l(phoneNumber, ""));
        }
        char[] charArray = b().toCharArray();
        Intrinsics.i(charArray, "toCharArray(...)");
        if (C1089n.A(charArray)) {
            sb.append(c());
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        String strL = new Regex("\\s").l(string, "");
        Locale locale = Locale.getDefault();
        Intrinsics.i(locale, "getDefault(...)");
        String lowerCase = strL.toLowerCase(locale);
        Intrinsics.i(lowerCase, "toLowerCase(...)");
        this.filterKeyword = lowerCase;
        return lowerCase;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final String getPhoneticName() {
        return this.phoneticName;
    }

    public final void i1() {
        V().f(null);
        V().g(null);
    }

    public final void i2(w wVar) {
        Intrinsics.j(wVar, "<set-?>");
        this.type = wVar;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final long getPlusDirectChatId() {
        return this.plusDirectChatId;
    }

    public final void j2(d dVar) {
        Intrinsics.j(dVar, "<set-?>");
        this.userType = dVar;
    }

    @Override // ry0.InterfaceC1082g
    public String k() {
        return String.valueOf(this.id);
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    public final void k1(String str) {
        this.accessPermit = str;
    }

    public final void k2(String str) {
        this.uuid = str;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final Long getPrimaryKey() {
        return this.primaryKey;
    }

    public final synchronized void l2(String str) {
        this.v = str;
        this.jvField = null;
    }

    public final boolean m(long chatId) {
        return this.involvedChatIds.add(Long.valueOf(chatId));
    }

    public final void n1(String str) {
        this.accessPermitInAttachment = str;
    }

    public final synchronized void n2(String str) {
        this.vBoard = str;
        this.jBoardField = null;
    }

    public final CharSequence o0() {
        return t.C().getDefaultEmoticonManager().d(this.statusMessage, 0.7f, false);
    }

    public final void o1(long j) {
        this.accountId = j;
    }

    public final void o2(UserDto userDto) {
        String string;
        Intrinsics.j(userDto, "userDto");
        try {
            this.id = userDto.getUserId();
            this.accountId = userDto.getAccountId();
            this.userType = d.INSTANCE.a(userDto.getUserType());
            this.type = w.INSTANCE.a(userDto.getType());
            this.isSuspended = userDto.getSuspended();
            N1(userDto.getMemorial());
            if (E0()) {
                string = App.I.a().getString(2132026088);
                Intrinsics.g(string);
            } else {
                string = StringsKt__StringsKt.K1(userDto.getNickName()).toString();
            }
            S1(string);
            this.statusMessage = userDto.getStatusMessage();
            this.statusActionToken = userDto.getScreenToken();
            d2(userDto.getProfileImageUrl());
            D1(userDto.getFullProfileImageUrl());
            V1(userDto.getOriginalProfileImageUrl());
            this.phoneNumber = userDto.getPhoneNumber();
            Long directChatId = userDto.getDirectChatId();
            this.plusDirectChatId = directChatId != null ? directChatId.longValue() : 0L;
            String uuid = userDto.getUuid();
            if (uuid != null) {
                this.uuid = uuid;
            }
            String accessPermit = userDto.getAccessPermit();
            if (accessPermit != null) {
                this.accessPermit = accessPermit;
            }
            JsonObject ext = userDto.getExt();
            if (ext != null) {
                b.a aVar = Ry0.b.d;
                aVar.a();
                x1(aVar.b(JsonObject.Companion.serializer(), ext));
            }
            Boolean verifiedCreator = userDto.getVerifiedCreator();
            this.isVerifiedCreator = verifiedCreator != null ? verifiedCreator.booleanValue() : false;
            C1(userDto.getFriendNickName());
            Boolean favorite = userDto.getFavorite();
            this.isFavorite = favorite != null ? favorite.booleanValue() : false;
            Boolean hidden = userDto.getHidden();
            this.isHidden = hidden != null ? hidden.booleanValue() : false;
            Boolean suspectedImpostor = userDto.getSuspectedImpostor();
            this.isSuspectedImpostorForDb = suspectedImpostor != null ? suspectedImpostor.booleanValue() : false;
            Boolean purged = userDto.getPurged();
            this.isPurged = purged != null ? purged.booleanValue() : false;
        } catch (Throwable th) {
            if (!E0()) {
                throw th;
            }
        }
    }

    public final CharSequence p0() {
        FM.a defaultEmoticonManager = t.C().getDefaultEmoticonManager();
        String str = this.statusMessage;
        return defaultEmoticonManager.d(str != null ? new Regex("(\r\n|\r|\n)").l(str, " ") : null, 0.7f, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p2(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.kakao.talk.db.model.Friend.c
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.db.model.Friend$c r0 = (com.kakao.talk.db.model.Friend.c) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.db.model.Friend$c r0 = new com.kakao.talk.db.model.Friend$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.D
            Jp.a r5 = (Jp.a) r5
            java.lang.Object r6 = r0.C
            com.kakao.talk.db.model.Friend r6 = (com.kakao.talk.db.model.Friend) r6
            kotlin.ResultKt.b(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L80
        L34:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3c:
            kotlin.ResultKt.b(r7)
            com.kakao.talk.application.App$a r7 = com.kakao.talk.application.App.I
            com.kakao.talk.application.App r7 = r7.a()
            Vh.F r7 = Vh.G.a(r7)
            OA.f r7 = r7.D()
            java.util.Map r7 = r7.b()
            if (r7 != 0) goto L56
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L56:
            java.lang.Object r6 = r7.get(r6)
            Jp.a r6 = (Jp.a) r6
            if (r6 == 0) goto L64
            java.lang.String r7 = r6.getPhoneNumber()
            if (r7 != 0) goto L69
        L64:
            java.lang.String r7 = new java.lang.String
            r7.<init>()
        L69:
            r5.phoneNumber = r7
            IZ.J r7 = IZ.J.a
            Xq.y2 r2 = Xq.y2.C
            Xq.p1 r2 = r2.D()
            r0.C = r5
            r0.D = r6
            r0.G = r3
            java.lang.Object r7 = r7.i(r2, r0)
            if (r7 != r1) goto L80
            return r1
        L80:
            MA.u r0 = MA.u.NOT_USE
            if (r7 == r0) goto L99
            r7 = 0
            if (r6 == 0) goto L8c
            java.lang.String r0 = r6.getPhoneticName()
            goto L8d
        L8c:
            r0 = r7
        L8d:
            r5.W1(r0)
            if (r6 == 0) goto L96
            java.lang.String r7 = r6.getName()
        L96:
            r5.r1(r7)
        L99:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.Friend.p2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void q(boolean hidden) {
        this.isHidden = hidden;
        if (hidden) {
            this.isFavorite = false;
        }
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final long getStatusActionToken() {
        return this.statusActionToken;
    }

    public final void q1(boolean z) {
        if (D0()) {
            z = false;
        }
        this.isBrandNew = z;
        if (z) {
            this.newBadgeSeenAt = System.currentTimeMillis() / ((long) 1000);
        }
    }

    public final void r1(String str) {
        this.contactName = str;
        b2(null);
        A1(new String());
    }

    public final void r2(u.a model) {
        Intrinsics.j(model, "model");
        this.id = model.g();
        this.accountId = model.a();
        this.userType = d.INSTANCE.a(model.o());
        this.type = w.INSTANCE.a(model.l());
        this.isSuspended = model.v();
        l2(model.q());
        S1(model.h());
        this.statusMessage = model.n();
        this.statusActionToken = model.m();
        d2(model.k());
        D1(model.f());
        V1(model.i());
        this.phoneNumber = model.j();
        this.plusDirectChatId = model.b();
        this.uuid = model.p();
        Qr.f fVarD = model.d();
        if (fVarD instanceof f.Update) {
            x1((String) ((f.Update) fVarD).a());
        }
        C1(model.e());
        this.isFavorite = model.r();
        this.isHidden = model.s();
        this.isSuspectedImpostorForDb = model.u();
        this.isPurged = model.t();
        Integer numC = model.c();
        this.encryptType = numC != null ? numC.intValue() : 0;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final void s1(long j) {
        this.createdAt = j;
    }

    public final void t1(boolean z) {
        this.isDirty = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("id: ");
        sb.append(this.id);
        sb.append(", ");
        sb.append("nickName: ");
        sb.append(this.nickName);
        sb.append(", ");
        sb.append("type: ");
        sb.append(this.type);
        sb.append(", ");
        sb.append("createdAt: ");
        sb.append(this.createdAt);
        sb.append(", ");
        sb.append("encrypt: ");
        sb.append(this.encryptType);
        sb.append(", ");
        sb.append("phoneticName: ");
        sb.append(this.phoneticName);
        sb.append(", ");
        sb.append("contactName: ");
        sb.append(this.contactName);
        sb.append(", ");
        sb.append("phoneNumber: ");
        sb.append(getPhoneNumber());
        sb.append(", ");
        sb.append("profileImageURL: ");
        sb.append(this.profileImageUrl);
        sb.append(", ");
        sb.append("statusMessage: ");
        sb.append(this.statusMessage);
        sb.append(", ");
        sb.append("chatRoomId: ");
        sb.append(this.plusDirectChatId);
        sb.append(", ");
        sb.append("position: ");
        sb.append(this.position);
        sb.append(", ");
        sb.append("brand_new: ");
        sb.append(C0());
        sb.append(", ");
        sb.append("friendNickName: ");
        sb.append(this.friendNickname);
        sb.append(", ");
        sb.append("accountId: ");
        sb.append(this.accountId);
        sb.append(", ");
        sb.append("hidden: ");
        sb.append(this.isHidden);
        sb.append(", ");
        sb.append("user_type: ");
        sb.append(this.userType);
        sb.append(", ");
        sb.append("isVerifiedCreator: ");
        sb.append(this.isVerifiedCreator);
        sb.append(", ");
        sb.append("involved_chat_id: ");
        Iterator<Long> it = this.involvedChatIds.iterator();
        while (it.hasNext()) {
            sb.append(it.next().longValue());
            sb.append(", ");
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public final boolean u() {
        return this.id == C0989d.a(Kp.b.a).getUserId();
    }

    public final void u2(A model) {
        Intrinsics.j(model, "model");
        this.id = model.f();
        this.accountId = model.b();
        this.userType = d.INSTANCE.a(model.l());
        this.type = w.INSTANCE.a(model.k());
        this.isSuspended = model.o();
        S1(model.h());
        Qr.f fVarJ = model.j();
        if (fVarJ instanceof f.Update) {
            d2((String) ((f.Update) fVarJ).a());
        }
        Qr.f fVarE = model.e();
        if (fVarE instanceof f.Update) {
            D1((String) ((f.Update) fVarE).a());
        }
        Qr.f fVarI = model.i();
        if (fVarI instanceof f.Update) {
            V1((String) ((f.Update) fVarI).a());
        }
        this.accessPermit = model.a();
        this.isSuspectedImpostorForDb = model.n();
        Qr.f fVarM = model.m();
        if (fVarM instanceof f.Update) {
            l2((String) ((f.Update) fVarM).a());
        }
        K1(model.g());
        this.plusDirectChatId = model.c();
    }

    public final void v(boolean isPurged) {
        this.isPurged = isPurged;
        if (isPurged) {
            this.isHidden = false;
            C1(null);
        }
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final w getType() {
        return this.type;
    }

    public final void v2(UserAddOrUpdateModel.User model) {
        Intrinsics.j(model, "model");
        this.id = model.getId();
        this.accountId = model.getAccountId();
        this.userType = d.INSTANCE.a(model.getUserType());
        this.type = w.INSTANCE.a(model.getRelation());
        this.isSuspended = model.getIsSuspended();
        N1(model.getIsMemorial());
        S1(model.getNickName());
        this.statusMessage = model.getStatusMessage();
        this.statusActionToken = model.getScreenToken();
        d2(model.getProfileImageUrl());
        D1(model.getFullProfileImageUrl());
        V1(model.getOriginalProfileImageUrl());
        this.phoneNumber = model.getPhoneNumber();
        Qr.f<String> fVarA = model.a();
        if (fVarA instanceof f.Update) {
            this.accessPermit = (String) ((f.Update) fVarA).a();
        }
        this.isVerifiedCreator = model.getIsVerifiedCreator();
        C1(model.getFriendNickName());
        this.isFavorite = model.getIsFavorite();
        this.isHidden = model.getIsHidden();
        this.isSuspectedImpostorForDb = model.getIsSuspectedImpostor();
        this.isPurged = model.getIsPurged();
    }

    public final void w() {
        this.type = w.Unknown;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final d getUserType() {
        return this.userType;
    }

    public final void w1(int i) {
        this.encryptType = i;
    }

    public final void w2(UserAddOrUpdateModelFromMember model) {
        Intrinsics.j(model, "model");
        this.id = model.getId();
        this.accountId = model.getAccountId();
        this.userType = d.INSTANCE.a(model.getUserType());
        this.type = w.INSTANCE.a(model.getRelation());
        this.isSuspended = model.getIsSuspended();
        S1(model.getNickName());
        Qr.f<String> fVarI = model.i();
        if (fVarI instanceof f.Update) {
            d2((String) ((f.Update) fVarI).a());
        }
        Qr.f<String> fVarD = model.d();
        if (fVarD instanceof f.Update) {
            D1((String) ((f.Update) fVarD).a());
        }
        Qr.f<String> fVarH = model.h();
        if (fVarH instanceof f.Update) {
            V1((String) ((f.Update) fVarH).a());
        }
        this.accessPermit = model.getAccessPermit();
        this.isSuspectedImpostorForDb = model.getIsSuspectedImpostor();
        Qr.f<String> fVarC = model.c();
        if (fVarC instanceof f.Update) {
            T().h((String) ((f.Update) fVarC).a());
        }
        K1(model.getInvolvedChatIds());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        HashMap map = new HashMap();
        map.put("v", T().b());
        map.put("ext", x0().b());
        map.put("id", Long.valueOf(this.id));
        map.put("type", Integer.valueOf(this.type.getValue()));
        map.put("uuid", this.uuid);
        map.put("phone_number", getPhoneNumber());
        map.put("name", this.nickName);
        map.put("nick_name", this.friendNickname);
        map.put("phonetic_name", this.phoneticName);
        map.put("profile_image_url", this.profileImageUrl);
        map.put("full_profile_image_url", this.fullProfileImageUrl);
        map.put("original_profile_image_url", this.originalProfileImageUrl);
        map.put("status_message", this.statusMessage);
        map.put("chat_id", Long.valueOf(this.plusDirectChatId));
        map.put("position", Integer.valueOf(this.position));
        map.put("brand_new", Boolean.valueOf(C0()));
        map.put("favorite", Boolean.valueOf(this.isFavorite));
        map.put("user_type", Integer.valueOf(this.userType.getValue()));
        map.put("account_id", Long.valueOf(this.accountId));
        map.put("involved_chat_ids", new JSONArray((Collection) this.involvedChatIds).toString());
        map.put("hidden", Boolean.valueOf(this.isHidden));
        map.put("purged", Boolean.valueOf(this.isPurged));
        map.put("created_at", Long.valueOf(this.createdAt));
        map.put("contact_name", this.contactName);
        map.put("enc", Integer.valueOf(this.encryptType));
        map.put("board_v", V().b());
        map.put("new_badge_updated_at", Long.valueOf(this.newBadgeUpdatedAt));
        map.put("new_badge_seen_at", Long.valueOf(this.newBadgeSeenAt));
        map.put("status_action_token", Long.valueOf(this.statusActionToken));
        map.put("access_permit", this.accessPermit);
        map.put("suspected_impostor", Boolean.valueOf(Y0()));
        map.put("OPEN_CHAT_MEMBER_FIELD", this.openLinkField);
        map.put("verified_creator", Boolean.valueOf(this.isVerifiedCreator));
        dest.writeMap(map);
    }

    public final void x() {
        W1(null);
        this.phoneNumber = new String();
        C1(null);
        this.newBadgeSeenAt = 0L;
        this.newBadgeUpdatedAt = 0L;
        this.statusActionToken = 0L;
    }

    public final synchronized FriendExtField x0() {
        FriendExtField friendExtFieldA;
        friendExtFieldA = this.jExtField;
        if (friendExtFieldA == null) {
            friendExtFieldA = FriendExtField.INSTANCE.a(this.ext);
            this.jExtField = friendExtFieldA;
        }
        return friendExtFieldA;
    }

    public final synchronized void x1(String str) {
        this.ext = str;
        this.jExtField = null;
    }

    public final void x2(boolean isHidden) {
        this.isHidden = isHidden;
    }

    public final void y1(boolean z) {
        this.isFavorite = z;
    }

    public final void z() {
        W1(null);
        r1(null);
    }

    public final boolean z0() {
        return !T0();
    }

    public final void z2(String phoneNumber) {
        if (phoneNumber == null) {
            phoneNumber = new String();
        }
        this.phoneNumber = phoneNumber;
    }

    public /* synthetic */ Friend(UserDto userDto, DefaultConstructorMarker defaultConstructorMarker) {
        this(userDto);
    }

    public Friend() {
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
    }

    public Friend(long j, String str, String str2, w wVar, boolean z) {
        Intrinsics.j(wVar, "type");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        if (j > 0) {
            this.id = j;
        }
        if (str != null && (!StringsKt__StringsKt.z0(str))) {
            S1(str);
        }
        this.type = wVar;
        d2(str2);
        if (z) {
            this.userType = d.PLUS_FRIEND;
        }
        if (E0()) {
            S1(App.I.a().getString(2132026088));
        }
    }

    public Friend(mn.a aVar) {
        Intrinsics.j(aVar, "attachment");
        w wVar = w.UNDEFINED;
        this.type = wVar;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        if (aVar.getUserId() > 0) {
            this.id = aVar.getUserId();
        }
        this.accountId = aVar.getAccountId();
        String nickName = aVar.getNickName();
        if (nickName != null) {
            nickName = StringsKt__StringsKt.z0(nickName) ? null : nickName;
            if (nickName != null) {
                S1(nickName);
            }
        }
        this.type = wVar;
        this.userType = aVar.getUserType();
        this.accessPermit = aVar.getAccessPermit();
        if (E0()) {
            S1(App.I.a().getString(2132026088));
        }
    }

    public Friend(p pVar) throws JSONException {
        Intrinsics.j(pVar, "friendEntity");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        try {
            this.primaryKey = pVar.getPrimaryKey();
            Long userId = pVar.getUserId();
            this.id = userId != null ? userId.longValue() : 0L;
            Integer encryptType = pVar.getEncryptType();
            this.encryptType = encryptType != null ? encryptType.intValue() : 0;
            d dVarA = d.INSTANCE.a(pVar.getUserType());
            this.userType = dVarA;
            this.type = w.INSTANCE.a(pVar.getRelation());
            this.plusDirectChatId = pVar.getChatId();
            Long accountId = pVar.getAccountId();
            this.accountId = accountId != null ? accountId.longValue() : 0L;
            Long createdAt = pVar.getCreatedAt();
            this.createdAt = createdAt != null ? createdAt.longValue() : 0L;
            this.isHidden = pVar.getHidden();
            this.isPurged = pVar.getPurged();
            this.isSuspended = pVar.getSuspended();
            this.isFavorite = pVar.getFavorite();
            this.position = pVar.getPosition();
            q1(pVar.getBrandNew());
            J1(pVar.getInvolvedChatIds());
            Long newBadgeUpdatedAt = pVar.getNewBadgeUpdatedAt();
            this.newBadgeUpdatedAt = newBadgeUpdatedAt != null ? newBadgeUpdatedAt.longValue() : 0L;
            Long newBadgeSeenAt = pVar.getNewBadgeSeenAt();
            this.newBadgeSeenAt = newBadgeSeenAt != null ? newBadgeSeenAt.longValue() : 0L;
            Long statusActionToken = pVar.getStatusActionToken();
            this.statusActionToken = statusActionToken != null ? statusActionToken.longValue() : 0L;
            this.accessPermit = pVar.getAccessPermit();
            this.isSuspectedImpostorForDb = pVar.getSuspectedImpostor();
            if (dVarA != d.PLUS_FRIEND && dVarA != d.NOT_ADDIBLE_PLUS_FRIEND) {
                l2(pVar.getV());
                W1(pVar.getPhoneticName());
                d2(pVar.getProfileImageUrl());
                D1(pVar.getFullProfileImageUrl());
                V1(pVar.getOriginalProfileImageUrl());
                this.uuid = pVar.getUuid();
                this.phoneNumber = pVar.getPhoneNumber();
                this.statusMessage = pVar.getStatusMessage();
                S1(pVar.getName());
                C1(pVar.getNickname());
                x1(pVar.getExt());
                r1(pVar.getContactName());
                n2(pVar.getBoardV());
            } else {
                l2(pVar.j(pVar.getV()));
                W1(pVar.j(pVar.getPhoneticName()));
                d2(pVar.j(pVar.getProfileImageUrl()));
                D1(pVar.j(pVar.getFullProfileImageUrl()));
                V1(pVar.j(pVar.getOriginalProfileImageUrl()));
                this.uuid = pVar.j(pVar.getUuid());
                String strJ = pVar.j(pVar.getPhoneNumber());
                this.phoneNumber = strJ == null ? new String() : strJ;
                this.statusMessage = pVar.j(pVar.getStatusMessage());
                String strJ2 = pVar.j(pVar.getName());
                S1(strJ2 == null ? new String() : strJ2);
                C1(pVar.j(pVar.getNickname()));
                x1(pVar.j(pVar.getExt()));
                r1(pVar.j(pVar.getContactName()));
                n2(pVar.j(pVar.getBoardV()));
            }
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
        } catch (Exception unused) {
            if (!E0()) {
                throw new JSONException("putCommonReadable failed.");
            }
        }
    }

    public Friend(F f) throws JSONException {
        Intrinsics.j(f, "recommendedUserEntity");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        try {
            this.id = f.getUserId();
            Integer encryptType = f.getEncryptType();
            this.encryptType = encryptType != null ? encryptType.intValue() : 0;
            d2(f.c(f.getProfileImageUrl()));
            D1(f.c(f.getFullProfileImageUrl()));
            V1(f.c(f.getOriginalProfileImageUrl()));
            this.uuid = f.c(f.getUuid());
            String strC = f.c(f.getPhoneNumber());
            this.phoneNumber = strC == null ? new String() : strC;
            this.statusMessage = f.c(f.getStatusMessage());
            String strC2 = f.c(f.getNickName());
            S1(strC2 == null ? new String() : strC2);
            this.userType = d.INSTANCE.a(f.getUserType());
            x1(f.c(f.getExt()));
            this.type = w.INSTANCE.a(f.getType());
            Long accountId = f.getAccountId();
            this.accountId = accountId != null ? accountId.longValue() : 0L;
            Boolean hidden = f.getHidden();
            this.isHidden = hidden != null ? hidden.booleanValue() : false;
            Boolean suspended = f.getSuspended();
            this.isSuspended = suspended != null ? suspended.booleanValue() : false;
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
            this.accessPermit = f.getAccessPermit();
            this.isSuspectedImpostorForDb = f.getSuspectedImpostor();
            this.isVerifiedCreator = f.getVerifiedCreator();
        } catch (Exception unused) {
            if (!E0()) {
                throw new JSONException("putCommonReadable failed.");
            }
        }
    }

    public Friend(z zVar) throws JSONException {
        Intrinsics.j(zVar, "entity");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        d dVar = d.NORMAL;
        this.userType = dVar;
        HashSet hashSet = new HashSet();
        this.involvedChatIds = hashSet;
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        try {
            this.primaryKey = zVar.getPrimaryKey();
            this.id = zVar.getUserId();
            this.encryptType = zVar.getEncryptType();
            d2(zVar.a(zVar.getProfileImageUrl()));
            D1(zVar.a(zVar.getFullProfileImageUrl()));
            V1(zVar.a(zVar.getOriginalProfileImageUrl()));
            hashSet.add(Long.valueOf(zVar.getInvolvedChatId()));
            String strA = zVar.a(zVar.getNickname());
            S1(strA == null ? new String() : strA);
            this.userType = dVar;
            this.type = w.INSTANCE.a(zVar.getType());
            if (E0()) {
                S1(App.I.a().getString(2132026088));
                d2(null);
                D1(null);
                V1(null);
            }
            long linkId = zVar.getLinkId();
            boolean isReported = zVar.getIsReported();
            Long profileLinkId = zVar.getProfileLinkId();
            long jLongValue = profileLinkId != null ? profileLinkId.longValue() : -1L;
            int memberType = zVar.getMemberType();
            Integer profileType = zVar.getProfileType();
            int iIntValue = profileType != null ? profileType.intValue() : 0;
            Long privilege = zVar.getPrivilege();
            this.openLinkField = new OpenChatMemberField(linkId, isReported, jLongValue, memberType, iIntValue, privilege != null ? privilege.longValue() : 0L);
        } catch (Exception unused) {
            if (!E0()) {
                throw new JSONException("putCommonReadable failed.");
            }
        }
    }

    public Friend(UserDto userDto) {
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        o2(userDto);
    }

    public Friend(Friend friend) {
        Friend friendB;
        Intrinsics.j(friend, "member");
        w wVar = w.UNDEFINED;
        this.type = wVar;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        try {
            this.id = friend.id;
            d2(friend.profileImageUrl);
            D1(friend.fullProfileImageUrl);
            V1(friend.originalProfileImageUrl);
            this.statusMessage = friend.statusMessage;
            C1(friend.b());
            this.userType = d.INSTANCE.a(friend.userType.getValue());
            w wVar2 = friend.type;
            if (wVar2 == wVar && (friendB = e1.a.b(friend.id)) != null) {
                wVar2 = friendB.type;
            }
            this.type = w.INSTANCE.a(wVar2 != null ? wVar2.getValue() : wVar.getValue());
            this.accountId = friend.accountId;
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            } else if (T0()) {
                S1(friend.nickName);
            }
            this.isVerifiedCreator = friend.isVerifiedCreator;
        } catch (Exception unused) {
            E0();
        } catch (Throwable unused2) {
        }
    }

    public Friend(UserAddModelFromExpertProfile userAddModelFromExpertProfile) {
        Intrinsics.j(userAddModelFromExpertProfile, "model");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        this.id = userAddModelFromExpertProfile.getId();
        S1(userAddModelFromExpertProfile.getNickName());
        d2(userAddModelFromExpertProfile.getProfileImageUrl());
        D1(userAddModelFromExpertProfile.getFullProfileImageUrl());
        V1(userAddModelFromExpertProfile.getOriginalProfileImageUrl());
        this.accessPermit = userAddModelFromExpertProfile.getAccessPermit();
        this.statusMessage = userAddModelFromExpertProfile.getStatusMessage();
        this.statusActionToken = userAddModelFromExpertProfile.getScreenToken();
        this.isSuspended = userAddModelFromExpertProfile.getIsSuspended();
        N1(userAddModelFromExpertProfile.getIsMemorial());
        this.isSuspectedImpostorForDb = userAddModelFromExpertProfile.getIsSuspectedImposter();
        this.userType = userAddModelFromExpertProfile.getUserType();
        this.type = userAddModelFromExpertProfile.getRelation();
        T().h(userAddModelFromExpertProfile.getCountryIso());
    }

    public Friend(Parcel parcel) throws JSONException {
        String string;
        Intrinsics.j(parcel, "parcel");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        try {
            HashMap hashMap = parcel.readHashMap(Friend.class.getClassLoader());
            Intrinsics.h(hashMap, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
            if (hashMap.containsKey("id")) {
                this.id = vP.a.c(hashMap, "id");
            }
            if (hashMap.containsKey("enc")) {
                this.encryptType = vP.a.b(hashMap, "enc");
            }
            if (hashMap.containsKey("v")) {
                l2(vP.a.d(hashMap, "v"));
            }
            if (hashMap.containsKey("phonetic_name")) {
                W1(vP.a.d(hashMap, "phonetic_name"));
            }
            if (hashMap.containsKey("profile_image_url")) {
                d2(vP.a.d(hashMap, "profile_image_url"));
            }
            if (hashMap.containsKey("full_profile_image_url")) {
                D1(vP.a.d(hashMap, "full_profile_image_url"));
            }
            if (hashMap.containsKey("original_profile_image_url")) {
                V1(vP.a.d(hashMap, "original_profile_image_url"));
            }
            if (hashMap.containsKey("uuid")) {
                this.uuid = vP.a.d(hashMap, "uuid");
            }
            if (hashMap.containsKey("phone_number")) {
                String strD = vP.a.d(hashMap, "phone_number");
                this.phoneNumber = strD == null ? new String() : strD;
            }
            if (hashMap.containsKey("status_message")) {
                this.statusMessage = vP.a.d(hashMap, "status_message");
            }
            if (hashMap.containsKey("name")) {
                String strD2 = vP.a.d(hashMap, "name");
                S1((strD2 == null || (string = StringsKt__StringsKt.K1(strD2).toString()) == null) ? new String() : string);
            }
            if (hashMap.containsKey("nick_name")) {
                C1(vP.a.d(hashMap, "nick_name"));
            }
            if (hashMap.containsKey("user_type")) {
                this.userType = d.INSTANCE.a(vP.a.b(hashMap, "user_type"));
            }
            if (hashMap.containsKey("ext")) {
                x1(vP.a.d(hashMap, "ext"));
            }
            if (hashMap.containsKey("type")) {
                this.type = w.INSTANCE.a(vP.a.b(hashMap, "type"));
            }
            if (hashMap.containsKey("chat_id")) {
                this.plusDirectChatId = vP.a.c(hashMap, "chat_id");
            }
            if (hashMap.containsKey("account_id")) {
                this.accountId = vP.a.c(hashMap, "account_id");
            }
            if (hashMap.containsKey("created_at")) {
                this.createdAt = vP.a.c(hashMap, "created_at");
            }
            if (hashMap.containsKey("hidden")) {
                this.isHidden = vP.a.a(hashMap, "hidden");
            }
            if (hashMap.containsKey("purged")) {
                this.isPurged = vP.a.a(hashMap, "purged");
            }
            if (hashMap.containsKey("favorite")) {
                this.isFavorite = vP.a.a(hashMap, "favorite");
            }
            if (hashMap.containsKey("position")) {
                this.position = vP.a.b(hashMap, "position");
            }
            if (hashMap.containsKey("brand_new")) {
                q1(vP.a.a(hashMap, "brand_new"));
            }
            if (hashMap.containsKey("involved_chat_ids")) {
                J1(vP.a.d(hashMap, "involved_chat_ids"));
            }
            if (hashMap.containsKey("contact_name")) {
                r1(vP.a.d(hashMap, "contact_name"));
            }
            if (hashMap.containsKey("board_v")) {
                n2(vP.a.d(hashMap, "board_v"));
            }
            if (E0()) {
                S1(App.I.a().getString(2132026088));
            }
            if (hashMap.containsKey("new_badge_updated_at")) {
                this.newBadgeUpdatedAt = vP.a.c(hashMap, "new_badge_updated_at");
            }
            if (hashMap.containsKey("new_badge_seen_at")) {
                this.newBadgeSeenAt = vP.a.c(hashMap, "new_badge_seen_at");
            }
            if (hashMap.containsKey("status_action_token")) {
                this.statusActionToken = vP.a.c(hashMap, "status_action_token");
            }
            if (hashMap.containsKey("access_permit")) {
                this.accessPermit = vP.a.d(hashMap, "access_permit");
            }
            if (hashMap.containsKey("suspected_impostor")) {
                this.isSuspectedImpostorForDb = vP.a.a(hashMap, "suspected_impostor");
            }
            if (hashMap.containsKey("OPEN_CHAT_MEMBER_FIELD") && (hashMap.get("OPEN_CHAT_MEMBER_FIELD") instanceof OpenChatMemberField)) {
                Object obj = hashMap.get("OPEN_CHAT_MEMBER_FIELD");
                Intrinsics.h(obj, "null cannot be cast to non-null type com.kakao.talk.openlink.model.OpenChatMemberField");
                this.openLinkField = (OpenChatMemberField) obj;
            }
            if (hashMap.containsKey("verified_creator")) {
                this.isVerifiedCreator = vP.a.a(hashMap, "verified_creator");
            }
        } catch (JSONException e) {
            if (!E0()) {
                throw e;
            }
        } catch (Exception unused) {
            if (!E0()) {
                throw new JSONException("putCommonReadable failed.");
            }
        }
    }

    public Friend(OpenLinkProfile openLinkProfile) throws JSONException {
        Intrinsics.j(openLinkProfile, "openLinkProfile");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        D2(openLinkProfile);
    }

    public Friend(Member member, long j) {
        Intrinsics.j(member, "locoMember");
        this.type = w.UNDEFINED;
        this.nickName = new String();
        this.userType = d.NORMAL;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        this.type = w.Hint;
        FR.b.e(this, j);
        e1(member);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Friend(Member member, boolean z, long j, long j2) {
        this(member, j);
        Intrinsics.j(member, "locoMember");
        if (z) {
            this.userType = d.PLUS_FRIEND;
            this.plusDirectChatId = j2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Friend(BlockedUser blockedUser) {
        this(blockedUser.getUserId(), blockedUser.getNickname(), blockedUser.getProfileImageUrl(), w.UNDEFINED, blockedUser.getIsTalkChannel());
        Intrinsics.j(blockedUser, "blockedUser");
    }

    public Friend(long j, String str, String str2) {
        this.type = w.UNDEFINED;
        this.nickName = new String();
        d dVar = d.NORMAL;
        this.userType = dVar;
        this.involvedChatIds = new HashSet();
        this.createdAt = System.currentTimeMillis();
        this.phoneNumber = new String();
        this.filterKeyword = new String();
        this.openLinkField = OpenChatMemberField.I.a();
        this.id = j;
        if (str == null) {
            str = App.I.a().getResources().getString(2132026088);
            Intrinsics.i(str, "getString(...)");
        }
        S1(str);
        d2(null);
        D1(null);
        V1(null);
        this.statusMessage = new String();
        this.type = w.NotComplete;
        this.accountId = 0L;
        W1(new String());
        this.userType = dVar;
        if (str2 != null) {
            this.accessPermit = str2;
        }
    }

    public /* synthetic */ Friend(long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }
}
