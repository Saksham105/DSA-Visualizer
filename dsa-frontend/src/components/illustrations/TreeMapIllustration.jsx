
export default function TreeMapIllustration() {
  const nodes = [
    { x: 140, y: 15, value: 20 },
    { x: 85, y: 52, value: 10 },
    { x: 195, y: 52, value: 30 },
    { x: 55, y: 88, value: 5 },
    { x: 115, y: 88, value: 15 },
  ]

  const edges = [
    [140, 23, 85, 44],
    [140, 23, 195, 44],
    [85, 60, 55, 80],
    [85, 60, 115, 80],
  ]

  return (
    <svg
      viewBox="0 0 280 105"
      className="w-full h-full"
      xmlns="http://www.w3.org/2000/svg"
      role="img"
      aria-label="Tree illustration"
    >
      {/* Connections */}
      {edges.map(([x1, y1, x2, y2], index) => (
        <line
          key={index}
          x1={x1}
          y1={y1}
          x2={x2}
          y2={y2}
          stroke="#34d399"
          strokeWidth="1.5"
        />
      ))}

      {/* Nodes */}
      {nodes.map((node, index) => (
        <g key={index}>
          <circle
            cx={node.x}
            cy={node.y}
            r="14"
            fill="#1e293b"
            stroke="#34d399"
            strokeWidth="1.5"
          />

          <text
            x={node.x}
            y={node.y + 3.8}
            textAnchor="middle"
            fill="#e2e8f0"
            fontSize="18"
            fontWeight="bold"
            fontFamily="monospace"
          >
            {node.value}
          </text>
        </g>
      ))}
    </svg>
  )
}
