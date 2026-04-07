/** @type {import('tailwindcss').Config} */
export default {
    content: [
        "./index.html",
        "./src/**/*.{js,ts,jsx,tsx}",
    ],
    theme: {
        extend: {
            colors: {
                'egag-pink': '#FCE4EC',   // 보내주신 왼쪽 핑크
                'egag-blue': '#9FA8DA',   // 가운데 블루
                'egag-white': '#F1F3F2',  // 오른쪽 오프화이트
            },
        },
    },
    plugins: [],
}