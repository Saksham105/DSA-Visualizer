import Button from './Button.jsx'

export default function BackExecuteBar({
  onBack,
  onExecute,
  onLoadDefaults,
  isExecuteDisabled,
  isLoading,
  isLoadingDefaults,
}) {
  return (
    <div className="flex items-center justify-between border-t border-graphite-600 pt-4">
      <Button variant="ghost" onClick={onBack}>
        ← Back
      </Button>

      <div className="flex gap-2">
        <Button
          variant="secondary"
          onClick={onLoadDefaults}
          disabled={isLoading || isLoadingDefaults}
        >
          {isLoadingDefaults ? 'Loading…' : 'Use Default Operations'}
        </Button>

        <Button
          variant="primary"
          onClick={onExecute}
          disabled={isExecuteDisabled || isLoading || isLoadingDefaults}
        >
          {isLoading ? 'Running…' : 'Execute ▶'}
        </Button>
      </div>
    </div>
  )
}
