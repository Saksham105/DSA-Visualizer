
export default function StackIllustration() {
  const values = [40, 8, 25, 12]

  return (
    <svg
      viewBox="0 0 280 105"
      className="w-full h-20"
      xmlns="http://www.w3.org/2000/svg"
      role="img"
      aria-label="Stack illustration"
    >
      {values.map((value, index) => (
        <g key={index}>
          {/* Stack element */}
          <rect
            x="105"
            y={12 + index * 21}
            width="70"
            height="19"
            rx="3"
            fill="#1e293b"
            stroke="#34d399"
            strokeWidth="1.5"
          />

          {/* Value */}
          <text
            x="140"
            y={26 + index * 21}
            textAnchor="middle"
            fill="#e2e8f0"
            fontSize="20"
            fontWeight="bold"
            fontFamily="monospace"
          >
            {value}
          </text>
        </g>
      ))}

      {/* Top indicator */}
      {/* <path
        d="M 185 12 L 195 12 L 195 32"
        fill="none"
        stroke="#34d399"
        strokeWidth="1.5"
      />
      <path
        d="M 191 27 L 195 32 L 199 27"
        fill="none"
        stroke="#34d399"
        strokeWidth="1.5"
      /> */}

      <text
        x="205"
        y="24"
        fill="#34d399"
        fontSize="20"
        fontFamily="monospace"
      >
        TOP
      </text>
    </svg>
  )
}
