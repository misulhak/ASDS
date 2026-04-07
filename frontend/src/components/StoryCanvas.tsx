import { useLocation, useNavigate } from 'react-router-dom';
import { useState, useEffect } from 'react';

const StoryCanvas = () => {
    const location = useLocation();
    const navigate = useNavigate();

    // [수정] location.state에서 바로 데이터를 가져오거나,
    // ProtagonistSetup에서 보낸 방식에 맞춰 구조 분해 할당을 합니다.
    const [story] = useState(location.state?.storyData || null);

    useEffect(() => {
        console.log("Canvas에 도착한 데이터:", story); // 화면에 안 뜨면 이걸 확인!
    }, [story]);

    if (!story) {
        return (
            <div className="flex flex-col items-center justify-center h-[60vh]">
                <p className="text-2xl font-bold text-gray-400 mb-6">앗! 읽을 동화가 없어요 😢</p>
                <button onClick={() => navigate('/setup')} className="bg-egag-blue text-white px-8 py-3 rounded-full font-black">
                    처음부터 만들기
                </button>
            </div>
        );
    }

    return (
        <div className="max-w-5xl mx-auto p-6 md:p-12 animate-in fade-in duration-1000">
            {/* 1. 동화 제목 */}
            <div className="bg-white rounded-[3rem] p-8 shadow-xl border-4 border-egag-pink mb-10 text-center transform -rotate-1">
                <h1 className="text-4xl md:text-5xl font-black text-egag-blue tracking-tight">
                    ✨ {story.title} ✨
                </h1>
            </div>

            <div className="grid grid-cols-1 lg:grid-cols-2 gap-10 items-start">
                {/* 2. 왼쪽: AI 삽화 */}
                <div className="bg-white p-4 rounded-[2.5rem] shadow-2xl border-2 border-egag-pink transform rotate-1">
                    <img
                        src={story.imageUrl}
                        alt="동화 삽화"
                        className="w-full h-auto rounded-[2rem] object-cover border-4 border-dashed border-egag-pink/20"
                    />
                </div>

                {/* 3. 오른쪽: 본문과 선택지 */}
                <div className="flex flex-col gap-8">
                    <div className="bg-white/90 backdrop-blur-sm p-8 rounded-[3rem] shadow-inner border-2 border-white min-h-[300px] flex items-center">
                        <p className="text-2xl md:text-3xl font-bold leading-relaxed text-gray-800 break-keep">
                            {story.content}
                        </p>
                    </div>

                    <div className="flex flex-col gap-5">
                        {story.options?.map((option: any) => (
                            <button
                                key={option.optionId}
                                className="bg-white hover:bg-egag-pink hover:text-white border-4 border-egag-pink p-6 rounded-[2rem] text-xl md:text-2xl font-black transition-all shadow-[0_8px_0_#F8BBD0] active:translate-y-2 active:shadow-none text-egag-dark text-left px-10"
                                onClick={() => console.log('선택!', option.optionId)}
                            >
                                🌈 {option.optionText}
                            </button>
                        ))}
                    </div>
                </div>
            </div>
        </div>
    );
};

export default StoryCanvas;