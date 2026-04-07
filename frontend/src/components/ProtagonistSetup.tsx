import { useState } from 'react';
import { useNavigate } from 'react-router-dom'; // 페이지 이동을 위해 추가
import axios from 'axios'; // API 호출을 위해 추가

const ProtagonistSetup = () => {
    const navigate = useNavigate(); // 페이지 이동 함수
    const [step, setStep] = useState(1);
    const [name, setName] = useState('');
    const [personality, setPersonality] = useState('');
    const [isLoading, setIsLoading] = useState(false); // 로딩 상태 추가 ★

    const personalities = [
        { id: '용감한', label: '용감한', color: 'bg-pink-200', icon: '🦁' }, // id를 한글로 맞추면 AI가 더 잘 이해해요!
        { id: '다정한', label: '다정한', color: 'bg-blue-200', icon: '🐬' },
        { id: '똑똑한', label: '똑똑한', color: 'bg-yellow-200', icon: '🦉' },
        { id: '장난꾸러기', label: '장난꾸러기', color: 'bg-purple-200', icon: '🍭' }
    ];

    // [핵심] 서버로 데이터를 보내는 함수 ★
    const handleStartStory = async () => {
        if (!name || !personality) return;

        setIsLoading(true); // 로딩 시작!

        try {
            // 1. 백엔드 API 호출 (아까 만든 StoryController의 /start)
            const response = await axios.post('http://localhost:8080/api/stories/start', {
                name: name,
                personality: personality
            });

            console.log("동화 생성 성공!", response.data);

            // 2. 성공하면 데이터를 가지고 StoryCanvas 페이지로 이동!
            navigate('/canvas', { state: { storyData: response.data } });

        } catch (error) {
            console.error("동화 생성 실패:", error);
            alert("마법 주문이 꼬였나 봐요! 다시 시도해 볼까요?");
        } finally {
            setIsLoading(false); // 로딩 끝
        }
    };

    return (
        <div className="min-h-screen bg-[#fdf2f8] flex flex-col items-center justify-center p-4 font-['Nanum_Gothic']">
            {/* 로딩 화면 (이미지 생성 중일 때 보여줌) */}
            {isLoading && (
                <div className="fixed inset-0 bg-white/80 backdrop-blur-md z-[100] flex flex-col items-center justify-center">
                    <div className="text-6xl animate-bounce mb-4">🪄</div>
                    <h2 className="text-2xl font-black text-egag-blue animate-pulse">
                        AI 마법사가 그림을 그리고 있어요...
                    </h2>
                    <p className="mt-2 text-gray-400 font-bold text-lg">잠시만 기다려 줘! ✨</p>
                </div>
            )}

            {/* 진행바 */}
            <div className="mb-12 flex gap-4">
                <div className={`w-4 h-4 rounded-full ${step >= 1 ? 'bg-pink-400' : 'bg-gray-300'}`} />
                <div className={`w-4 h-4 rounded-full ${step >= 2 ? 'bg-pink-400' : 'bg-gray-300'}`} />
            </div>

            <div className="max-w-md w-full bg-white rounded-[40px] p-10 shadow-[0_20px_50px_rgba(0,0,0,0.05)] border-8 border-pink-50">
                {step === 1 ? (
                    <div className="text-center">
                        <h2 className="text-3xl font-bold text-pink-500 mb-8">안녕! 네 이름은 뭐야?</h2>
                        <input
                            type="text"
                            value={name}
                            onChange={(e) => setName(e.target.value)}
                            placeholder="이름을 알려줘!"
                            className="w-full text-center py-4 rounded-full border-4 border-pink-100 focus:outline-none focus:border-pink-300 text-xl transition-all"
                        />
                        <button
                            onClick={() => name && setStep(2)}
                            disabled={!name}
                            className="mt-10 w-full bg-pink-400 text-white py-4 rounded-full text-xl font-bold shadow-lg hover:bg-pink-500 hover:-translate-y-1 transition-all disabled:bg-gray-200"
                        >
                            다음으로 슝! ✨
                        </button>
                    </div>
                ) : (
                    <div className="text-center">
                        <h2 className="text-3xl font-bold text-blue-500 mb-8">{name}는 어떤 친구야?</h2>
                        <div className="grid grid-cols-2 gap-4">
                            {personalities.map((p) => (
                                <button
                                    key={p.id}
                                    onClick={() => setPersonality(p.id)}
                                    className={`p-6 rounded-[30px] border-4 transition-all flex flex-col items-center gap-2
                                        ${personality === p.id ? 'border-blue-400 scale-105' : 'border-transparent'}
                                        ${p.color} hover:brightness-95 active:scale-95`}
                                >
                                    <span className="text-4xl">{p.icon}</span>
                                    <span className="font-bold text-gray-700">{p.label}</span>
                                </button>
                            ))}
                        </div>
                        <button
                            onClick={handleStartStory} // 수정된 함수 연결!
                            disabled={!personality || isLoading}
                            className="mt-10 w-full bg-blue-400 text-white py-4 rounded-full text-xl font-bold shadow-lg hover:bg-blue-500 hover:-translate-y-1 transition-all disabled:bg-gray-200"
                        >
                            동화 속으로 출발! 🚀
                        </button>
                    </div>
                )}
            </div>
        </div>
    );
};

export default ProtagonistSetup;